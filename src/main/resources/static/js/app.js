function toggleNotif(event) {
    event.stopPropagation();
    var panel = document.getElementById('notifPanel');
    if (panel) {
        panel.classList.toggle('open');
    }
}

document.addEventListener('click', function (e) {
    var panel = document.getElementById('notifPanel');
    var btn = document.querySelector('.notif-btn');
    if (panel && panel.classList.contains('open')) {
        if (!panel.contains(e.target) && !(btn && btn.contains(e.target))) {
            panel.classList.remove('open');
        }
    }
});

/* Sidebar: recolhivel (desktop) + off-canvas (mobile) */
function toggleSidebar() {
    var isMobile = window.matchMedia('(max-width: 860px)').matches;
    if (isMobile) {
        var sb = document.querySelector('.sidebar');
        if (sb) sb.classList.toggle('open');
        return;
    }
    var collapsed = document.documentElement.classList.toggle('sidebar-collapsed');
    try {
        localStorage.setItem('bat-sidebar', collapsed ? 'collapsed' : 'expanded');
    } catch (e) {}
}

/* Helper: header CSRF para chamadas fetch (POST) */
function csrfHeaders() {
    var headers = { 'Content-Type': 'application/json' };
    var token = document.querySelector('meta[name="_csrf"]');
    var header = document.querySelector('meta[name="_csrf_header"]');
    if (token && header && token.content && header.content) {
        headers[header.content] = token.content;
    }
    return headers;
}
