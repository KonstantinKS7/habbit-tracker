document.addEventListener('DOMContentLoaded', function () {
    document.querySelectorAll('form[data-confirm]').forEach(function (f) {
        f.addEventListener('submit', function (e) {
            const msg = f.getAttribute('data-confirm') || 'Подтвердите действие';
            if (!confirm(msg)) {
                e.preventDefault();
            }
        });
    });

    // ajax toggle buttons
    document.querySelectorAll('button[data-ajax-toggle]').forEach(function (b) {
        b.addEventListener('click', function (e) {
            e.preventDefault();

            if (b.dataset.sending === "true") {
                return;
            }

            b.dataset.sending = "true"; // флаг "уже отправлено"
            b.disabled = true;           // блокируем кнопку
            const originalText = b.textContent;
            b.textContent = '...';

            const form = b.closest('form');
            if (!form) {
                b.disabled = false;
                b.dataset.sending = "false";
                b.textContent = originalText;
                return;
            }

            if (!window.fetch) {
                form.submit();
                return;
            }

            const action = form.getAttribute('action');
            const formData = new FormData(form);

            fetch(action, {
                method: 'POST',
                body: formData,
                credentials: 'same-origin'
            })
                .then(r => {
                    if (r.redirected) {
                        window.location.href = r.url;
                    } else {
                        window.location.reload();
                    }
                })
                .catch((error) => {
                    console.error('AJAX error:', error);
                    window.location.reload();
                });
        });
    });

    const af = document.querySelector('[autofocus]');
    if (af) af.focus();
});
