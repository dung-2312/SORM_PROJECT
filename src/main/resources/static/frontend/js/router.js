const routes = {
    '#/home': { path: 'pages/home.html' },
    '#/rooms': { path: 'pages/rooms.html', script: 'js/rooms.js' },
    '#/residents': { path: 'pages/residents.html', script: 'js/residents.js' }
};

const defaultRoute = '#/home';
const appRoot = document.getElementById('app-root');


const handleRouting = async () => {
    
    if (!localStorage.getItem('jwt_token')) {
        return; 
    }

    let path = window.location.hash || defaultRoute;
    
    const route = routes[path];
    
    const oldScript = document.getElementById('page-script');
    if (oldScript) {
        oldScript.remove();
    }

    if (route) {
        try {
            const response = await fetch(route.path);
            if (!response.ok) {
                throw new Error(`File ${route.path} not found.`);
            }
            const html = await response.text();
            
            appRoot.innerHTML = html;

            
            if (route.script) {
                const script = document.createElement('script');
                script.id = 'page-script'; 
                script.src = route.script;
                document.body.appendChild(script);
            }
        } catch (error) {
            appRoot.innerHTML = `<h1>Lỗi tải trang</h1><p>${error.message}</p>`;
            console.error('Routing Error:', error);
        }
    } else {
        appRoot.innerHTML = '<h1>404 - Trang không tồn tại</h1>';
    }
};


window.addEventListener('hashchange', handleRouting);

window.addEventListener('load', handleRouting);