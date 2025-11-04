// User Features Module (Bills, Service Requests, Profile)
// Depends on config.js (API_BASE_URL) and fpt-auth.js (FPTAuth)

(function(){
  const Json = (data) => JSON.stringify(data);
  const headers = () => ({ 'Content-Type': 'application/json' });

  async function httpGet(path){
    const res = await fetch(`${API_BASE_URL}${path}`);
    if(!res.ok) throw new Error(await res.text());
    return await res.json();
  }
  async function httpPost(path, body){
    const res = await fetch(`${API_BASE_URL}${path}`,{ method:'POST', headers: headers(), body: Json(body) });
    if(!res.ok) throw new Error(await res.text());
    return await res.json();
  }
  async function httpPut(path, body){
    const res = await fetch(`${API_BASE_URL}${path}`,{ method:'PUT', headers: headers(), body: Json(body) });
    if(!res.ok) throw new Error(await res.text());
    return await res.json();
  }

  // Bills
  async function loadBills(){
    const tbody = document.getElementById('bills-tbody');
    const alertBox = document.getElementById('bills-alert');
    alertBox.textContent = '';
    try{
      const bills = await httpGet('/bills');
      tbody.innerHTML = '';
      (bills || []).forEach(b => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
          <td>${b.id ?? ''}</td>
          <td>${escapeHtml(b.description || '')}</td>
          <td>${formatMoney(b.amount)}</td>
          <td>${b.dueDate || ''}</td>
          <td><span class="badge ${b.status==='PAID'?'bg-success':'bg-warning text-dark'}">${b.status||'PENDING'}</span></td>
          <td class="text-end">
            <button class="btn btn-sm btn-outline-primary" data-id="${b.id}" data-action="mark-paid">Đánh dấu đã trả</button>
          </td>`;
        tbody.appendChild(tr);
      });
    }catch(e){ alertBox.textContent = 'Không tải được danh sách hóa đơn.'; }
  }
  function bindBillsActions(){
    const tbody = document.getElementById('bills-tbody');
    tbody.addEventListener('click', async (e)=>{
      const btn = e.target.closest('button[data-action="mark-paid"]');
      if(!btn) return;
      const id = btn.getAttribute('data-id');
      try{
        // Minimal update: set status = PAID
        await httpPut(`/bills/${id}`, { status:'PAID' });
        await loadBills();
      }catch(err){ alert('Cập nhật hóa đơn thất bại'); }
    });
  }

  // Service Requests
  async function loadServiceRequests(){
    const tbody = document.getElementById('sr-tbody');
    const alertBox = document.getElementById('sr-alert');
    alertBox.textContent = '';
    try{
      const items = await httpGet('/servicerequests');
      tbody.innerHTML = '';
      (items || []).forEach(r => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
          <td>${r.id ?? ''}</td>
          <td>${escapeHtml(r.description || '')}</td>
          <td><span class="badge ${r.status==='DONE'?'bg-success':(r.status==='IN_PROGRESS'?'bg-info text-dark':'bg-secondary')}">${r.status||'NEW'}</span></td>
          <td>${r.createdAt || ''}</td>`;
        tbody.appendChild(tr);
      });
    }catch(e){ alertBox.textContent = 'Không tải được yêu cầu dịch vụ.'; }
  }
  function bindServiceForm(){
    const form = document.getElementById('sr-form');
    const input = document.getElementById('sr-input');
    form.addEventListener('submit', async (e)=>{
      e.preventDefault();
      const description = input.value.trim();
      if(!description) return;
      try{
        await httpPost('/servicerequests', { description, status:'NEW' });
        input.value='';
        await loadServiceRequests();
      }catch(err){ alert('Tạo yêu cầu thất bại'); }
    });
  }

  // Profile (Resident)
  async function loadProfile(){
    const nameEl = document.getElementById('pf-name');
    const phoneEl = document.getElementById('pf-phone');
    const emailEl = document.getElementById('pf-email');
    const idEl = document.getElementById('pf-id');
    const alertBox = document.getElementById('pf-alert');
    alertBox.textContent = '';
    try{
      const residents = await httpGet('/residents');
      const username = localStorage.getItem('username');
      // Heuristic: match by email or fullName contains username
      const me = (residents || []).find(r => r.email === username || (r.fullName||'').toLowerCase().includes((username||'').toLowerCase())) || residents?.[0];
      if(me){
        nameEl.value = me.fullName || '';
        phoneEl.value = me.phone || '';
        emailEl.value = me.email || '';
        idEl.value = me.id || '';
      }
    }catch(e){ alertBox.textContent = 'Không tải được hồ sơ.'; }
  }
  function bindProfileForm(){
    const form = document.getElementById('pf-form');
    form.addEventListener('submit', async (e)=>{
      e.preventDefault();
      const id = document.getElementById('pf-id').value;
      const payload = {
        fullName: document.getElementById('pf-name').value,
        phone: document.getElementById('pf-phone').value,
        email: document.getElementById('pf-email').value
      };
      try{
        await httpPut(`/residents/${id}`, payload);
        alert('Cập nhật hồ sơ thành công');
      }catch(err){ alert('Cập nhật hồ sơ thất bại'); }
    });
  }

  // Utils
  function formatMoney(v){
    const n = Number(v||0);
    return n.toLocaleString('vi-VN') + ' ₫';
  }
  function escapeHtml(s){ return String(s||'').replaceAll('&','&amp;').replaceAll('<','&lt;').replaceAll('>','&gt;'); }

  // Init on DOM ready if elements exist
  document.addEventListener('DOMContentLoaded', () => {
    if(document.getElementById('bills-tbody')){ loadBills(); bindBillsActions(); }
    if(document.getElementById('sr-tbody')){ loadServiceRequests(); bindServiceForm(); }
    if(document.getElementById('pf-form')){ loadProfile(); bindProfileForm(); }
  });
})();

