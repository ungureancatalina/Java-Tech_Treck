export const remoteLog = async (level: 'INFO' | 'WARN' | 'ERROR' | 'DEBUG', message: string, data?: any) => {
    const fullMessage = data ? `${message} | Data: ${JSON.stringify(data)}` : message;
    const user = window.localStorage.getItem("username") || "Anonymous";

    // Fallback to standard console so developers can see it in browser DevTools too
    if (level === 'ERROR') console.error(`[REMOTE] ${fullMessage}`);
    else if (level === 'WARN') console.warn(`[REMOTE] ${fullMessage}`);
    else if (level === 'DEBUG') console.debug(`[REMOTE] ${fullMessage}`);
    else console.log(`[REMOTE] ${fullMessage}`);

    try {
        await fetch('/api/client-logs', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ level, message: fullMessage, user }),
            // Keep alive ensures the request is sent even if user navigates away
            keepalive: true
        });
    } catch (e) {
        console.error("Failed to send log to backend", e);
    }
};

export const logger = {
    info: (msg: string, data?: any) => remoteLog('INFO', msg, data),
    warn: (msg: string, data?: any) => remoteLog('WARN', msg, data),
    error: (msg: string, data?: any) => remoteLog('ERROR', msg, data),
    debug: (msg: string, data?: any) => remoteLog('DEBUG', msg, data),
};
