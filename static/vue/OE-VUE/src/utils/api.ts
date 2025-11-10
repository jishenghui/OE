/**
 * API工具类 - 全局配置fetch请求，确保cookie和session正常传递
 */

// API基础URL
const BASE_URL = 'http://127.0.0.1:13400';

/**
 * 全局fetch请求配置
 * @param url API路径
 * @param options fetch选项
 * @returns Promise<any>
 */
export async function apiRequest(url: string, options: RequestInit = {}): Promise<any> {
  // 合并默认选项和用户选项
  const config: RequestInit = {
    ...options,
    // 确保携带凭证（cookies、session等）
    credentials: 'include',
    // 设置默认头部
    headers: {
      'Content-Type': 'application/json',
      ...options.headers
    }
  };
  
  try {
    // 发送请求
    const response = await fetch(`${BASE_URL}${url}`, config);
    
    // 解析响应
    const data = await response.json();
    
    // 统一处理响应格式
    return data;
  } catch (error) {
    console.error('API请求失败:', error);
    throw error;
  }
}

/**
 * POST请求 - FormData格式
 * @param url API路径
 * @param params 查询参数
 * @returns Promise<any>
 */
export async function postForm(url: string, params: Record<string, any>): Promise<any> {
  const formData = new URLSearchParams();
  
  // 添加参数
  Object.entries(params).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      formData.append(key, value.toString());
    }
  });
  
  return apiRequest(url, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/x-www-form-urlencoded'
    },
    body: formData
  });
}

/**
 * POST请求 - JSON格式
 * @param url API路径
 * @param data 请求数据
 * @returns Promise<any>
 */
export async function postJson(url: string, data: any): Promise<any> {
  return apiRequest(url, {
    method: 'POST',
    body: JSON.stringify(data)
  });
}

/**
 * GET请求
 * @param url API路径
 * @param params 查询参数
 * @returns Promise<any>
 */
export async function get(url: string, params?: Record<string, any>): Promise<any> {
  let fullUrl = url;
  
  // 构建查询字符串
  if (params && Object.keys(params).length > 0) {
    const queryString = new URLSearchParams(params).toString();
    fullUrl += `?${queryString}`;
  }
  
  return apiRequest(fullUrl, {
    method: 'GET'
  });
}

export default {
  request: apiRequest,
  get,
  postForm,
  postJson
};