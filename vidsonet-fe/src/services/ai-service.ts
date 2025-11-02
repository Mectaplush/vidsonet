import apiClient from '@/services/api-client';

export async function chatWithAI(message: string): Promise<string> {
  try {
    const res = await apiClient.post('/ai/chat', { message });
    const payload = res.data;

    // Nếu backend trả về ApiResponse<T>
    if (payload?.data && typeof payload.data.message === 'string') {
      return payload.data.message;
    }

    // Nếu backend trả trực tiếp { message: string }
    if (typeof payload?.message === 'string') {
      return payload.message;
    }

    return JSON.stringify(payload);
  } catch (err: any) {
    const serverMsg = err?.response?.data?.message ?? err?.message;
    throw new Error(serverMsg ?? 'AI request failed');
  }
}