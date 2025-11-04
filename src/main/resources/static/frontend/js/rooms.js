// Biến toàn cục để lưu trữ token, được lấy từ auth.js hoặc localStorage
const token = localStorage.getItem('jwt_token');

/**
 * Hàm chính để khởi tạo tất cả các chức năng cho trang quản lý phòng.
 * Hàm này sẽ được gọi bởi router.js SAU KHI HTML đã được chèn vào trang.
 */
function initializeRoomPage() {
    // Nếu không có token, không làm gì cả (trang sẽ bị chuyển hướng bởi auth.js)
    if (!token) {
        console.error("Authentication token not found. Redirecting to login.");
        return;
    }

    // Tải danh sách phòng ngay khi trang được khởi tạo
    loadRooms();

    // Tìm các phần tử trên trang
    const roomForm = document.getElementById('room-form');
    const addRoomBtn = document.getElementById('add-room-btn');
    const tableBody = document.getElementById('rooms-table-body');

    // Gắn các sự kiện (event listeners)
    if (roomForm) {
        roomForm.addEventListener('submit', handleFormSubmit);
    } else {
        console.error("Room form not found!");
    }

    if (addRoomBtn) {
        addRoomBtn.addEventListener('click', resetForm);
    } else {
        console.error("Add room button not found!");
    }

    if (tableBody) {
        tableBody.addEventListener('click', handleTableClick);
    } else {
        console.error("Rooms table body not found!");
    }
}

// --- CÁC HÀM XỬ LÝ LOGIC ---

// 1. Tải và hiển thị danh sách phòng (READ)
async function loadRooms() {
    try {
        const response = await fetch(`${API_BASE_URL}/rooms`, {
            headers: { 'Authorization': `Bearer ${token}` }
        });
        if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);

        const rooms = await response.json();
        const tableBody = document.getElementById('rooms-table-body');
        tableBody.innerHTML = ''; // Xóa dữ liệu cũ

        if (rooms.length === 0) {
            tableBody.innerHTML = '<tr><td colspan="6" class="text-center">Không có dữ liệu phòng.</td></tr>';
            return;
        }

        rooms.forEach(room => {
            // Hiển thị trạng thái với màu sắc tương ứng
            let statusBadge;
            switch(room.status) {
                case 'Available':
                    statusBadge = '<span class="badge bg-success">Còn trống</span>';
                    break;
                case 'Occupied':
                    statusBadge = '<span class="badge bg-warning text-dark">Đã có người ở</span>';
                    break;
                case 'Maintenance':
                    statusBadge = '<span class="badge bg-secondary">Bảo trì</span>';
                    break;
                default:
                    statusBadge = `<span class="badge bg-light text-dark">${room.status}</span>`;
            }

            const row = `
                <tr>
                    <td>${room.id}</td>
                    <td>${room.roomNumber}</td>
                    <td>${room.building}</td>
                    <td>${room.roomType}</td>
                    <td>${statusBadge}</td>
                    <td>
                        <button class="btn btn-sm btn-warning btn-edit" data-id="${room.id}" title="Sửa">
                            <i class="bi bi-pencil-square"></i>
                        </button>
                        <button class="btn btn-sm btn-danger btn-delete" data-id="${room.id}" title="Xóa">
                            <i class="bi bi-trash"></i>
                        </button>
                    </td>
                </tr>
            `;
            tableBody.innerHTML += row;
        });
    } catch (error) {
        console.error('Lỗi khi tải phòng:', error);
        alert('Đã xảy ra lỗi khi tải dữ liệu phòng. Vui lòng kiểm tra console.');
    }
}

// 2. Xử lý sự kiện submit form (CREATE / UPDATE)
async function handleFormSubmit(event) {
    event.preventDefault();

    const form = event.target;
    const roomId = form.querySelector('#roomId').value;
    const isUpdating = !!roomId;

    const roomData = {
        roomNumber: form.querySelector('#roomNumber').value,
        building: form.querySelector('#building').value,
        roomType: form.querySelector('#roomType').value,
        status: form.querySelector('#status').value,
        capacity: form.querySelector('#capacity').value,
        pricePerMonth: form.querySelector('#pricePerMonth').value,
    };
    
    // Thêm ID vào data nếu là cập nhật
    if (isUpdating) {
        roomData.id = roomId;
    }

    const url = isUpdating ? `${API_BASE_URL}/rooms/${roomId}` : `${API_BASE_URL}/rooms`;
    const method = isUpdating ? 'PUT' : 'POST';

    try {
        const response = await fetch(url, {
            method: method,
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify(roomData)
        });

        if (!response.ok) {
            const errorData = await response.json();
            throw new Error(errorData.message || 'Lưu thông tin phòng thất bại.');
        }

        const modalElement = document.getElementById('roomModal');
        const modal = bootstrap.Modal.getInstance(modalElement);
        if (modal) {
            modal.hide();
        }
        
        loadRooms(); // Tải lại danh sách

    } catch (error) {
        console.error('Lỗi khi lưu phòng:', error);
        alert('Lỗi: ' + error.message);
    }
}

// 3. Xử lý các sự kiện click trên bảng (Sửa / Xóa)
async function handleTableClick(event) {
    const target = event.target.closest('button');
    if (!target) return;

    const id = target.dataset.id;

    if (target.classList.contains('btn-edit')) {
        try {
            const response = await fetch(`${API_BASE_URL}/rooms/${id}`, {
                headers: { 'Authorization': `Bearer ${token}` }
            });
            if (!response.ok) throw new Error('Không thể lấy thông tin phòng.');

            const room = await response.json();
            
            document.getElementById('modalTitle').textContent = 'Cập nhật thông tin phòng';
            document.getElementById('roomId').value = room.id;
            document.getElementById('roomNumber').value = room.roomNumber;
            document.getElementById('building').value = room.building;
            document.getElementById('roomType').value = room.roomType;
            document.getElementById('status').value = room.status;
            document.getElementById('capacity').value = room.capacity;
            document.getElementById('pricePerMonth').value = room.pricePerMonth;

            const roomModal = new bootstrap.Modal(document.getElementById('roomModal'));
            roomModal.show();

        } catch (error) {
            console.error('Lỗi khi chuẩn bị sửa phòng:', error);
        }
    }

    if (target.classList.contains('btn-delete')) {
        if (confirm(`Bạn có chắc chắn muốn xóa phòng có ID ${id} không?`)) {
            try {
                const response = await fetch(`${API_BASE_URL}/rooms/${id}`, {
                    method: 'DELETE',
                    headers: { 'Authorization': `Bearer ${token}` }
                });

                if (!response.ok) throw new Error('Xóa phòng thất bại.');
                
                loadRooms(); // Tải lại danh sách
            } catch (error) {
                console.error('Lỗi khi xóa phòng:', error);
            }
        }
    }
}

// 4. Hàm reset form khi nhấn nút "Thêm mới"
function resetForm() {
    document.getElementById('modalTitle').textContent = 'Thêm phòng mới';
    document.getElementById('room-form').reset();
    document.getElementById('roomId').value = '';
}



initializeRoomPage();