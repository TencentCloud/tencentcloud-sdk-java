/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UsageDetailItem extends AbstractModel {

    /**
    * <p>主账号 UIN。</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>模型名称。</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>APIKey ID。</p>
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * <p>APIKey 名称。</p>
    */
    @SerializedName("ApiKeyName")
    @Expose
    private String ApiKeyName;

    /**
    * <p>请求 ID。</p>
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
    * <p>请求时间（RFC3339 格式）。</p>
    */
    @SerializedName("RequestTime")
    @Expose
    private String RequestTime;

    /**
    * <p>输入 token 数。</p>
    */
    @SerializedName("InputToken")
    @Expose
    private Long InputToken;

    /**
    * <p>缓存 token 数。</p>
    */
    @SerializedName("CacheToken")
    @Expose
    private Long CacheToken;

    /**
    * <p>输出 token 数。</p>
    */
    @SerializedName("OutputToken")
    @Expose
    private Long OutputToken;

    /**
    * <p>总 token 数。</p>
    */
    @SerializedName("TotalToken")
    @Expose
    private Long TotalToken;

    /**
    * <p>未命中缓存输入消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
    */
    @SerializedName("InputQuota")
    @Expose
    private String InputQuota;

    /**
    * <p>缓存消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
    */
    @SerializedName("CacheQuota")
    @Expose
    private String CacheQuota;

    /**
    * <p>输出消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
    */
    @SerializedName("OutputQuota")
    @Expose
    private String OutputQuota;

    /**
    * <p>总消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
    */
    @SerializedName("TotalQuota")
    @Expose
    private String TotalQuota;

    /**
    * <p>协议类型，如 /plan/v3/chat/completions</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>客户端会话标识（X-Session-ID 原值，≤256 字节）</p>
    */
    @SerializedName("SessionId")
    @Expose
    private String SessionId;

    /**
    * <p>写缓存（5 分钟 TTL）积分</p>
    */
    @SerializedName("CacheWrite5mQuota")
    @Expose
    private String CacheWrite5mQuota;

    /**
    * <p>写缓存（1 小时 TTL）积分</p>
    */
    @SerializedName("CacheWrite1hQuota")
    @Expose
    private String CacheWrite1hQuota;

    /**
    * <p>写缓存（5 分钟 TTL）token 数。</p>
    */
    @SerializedName("CacheWrite5mToken")
    @Expose
    private Long CacheWrite5mToken;

    /**
    * <p>写缓存（1 小时 TTL）token 数。</p>
    */
    @SerializedName("CacheWrite1hToken")
    @Expose
    private Long CacheWrite1hToken;

    /**
     * Get <p>主账号 UIN。</p> 
     * @return Uin <p>主账号 UIN。</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>主账号 UIN。</p>
     * @param Uin <p>主账号 UIN。</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>模型名称。</p> 
     * @return ModelName <p>模型名称。</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>模型名称。</p>
     * @param ModelName <p>模型名称。</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>APIKey ID。</p> 
     * @return ApiKeyId <p>APIKey ID。</p>
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set <p>APIKey ID。</p>
     * @param ApiKeyId <p>APIKey ID。</p>
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get <p>APIKey 名称。</p> 
     * @return ApiKeyName <p>APIKey 名称。</p>
     */
    public String getApiKeyName() {
        return this.ApiKeyName;
    }

    /**
     * Set <p>APIKey 名称。</p>
     * @param ApiKeyName <p>APIKey 名称。</p>
     */
    public void setApiKeyName(String ApiKeyName) {
        this.ApiKeyName = ApiKeyName;
    }

    /**
     * Get <p>请求 ID。</p> 
     * @return RequestId <p>请求 ID。</p>
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set <p>请求 ID。</p>
     * @param RequestId <p>请求 ID。</p>
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    /**
     * Get <p>请求时间（RFC3339 格式）。</p> 
     * @return RequestTime <p>请求时间（RFC3339 格式）。</p>
     */
    public String getRequestTime() {
        return this.RequestTime;
    }

    /**
     * Set <p>请求时间（RFC3339 格式）。</p>
     * @param RequestTime <p>请求时间（RFC3339 格式）。</p>
     */
    public void setRequestTime(String RequestTime) {
        this.RequestTime = RequestTime;
    }

    /**
     * Get <p>输入 token 数。</p> 
     * @return InputToken <p>输入 token 数。</p>
     */
    public Long getInputToken() {
        return this.InputToken;
    }

    /**
     * Set <p>输入 token 数。</p>
     * @param InputToken <p>输入 token 数。</p>
     */
    public void setInputToken(Long InputToken) {
        this.InputToken = InputToken;
    }

    /**
     * Get <p>缓存 token 数。</p> 
     * @return CacheToken <p>缓存 token 数。</p>
     */
    public Long getCacheToken() {
        return this.CacheToken;
    }

    /**
     * Set <p>缓存 token 数。</p>
     * @param CacheToken <p>缓存 token 数。</p>
     */
    public void setCacheToken(Long CacheToken) {
        this.CacheToken = CacheToken;
    }

    /**
     * Get <p>输出 token 数。</p> 
     * @return OutputToken <p>输出 token 数。</p>
     */
    public Long getOutputToken() {
        return this.OutputToken;
    }

    /**
     * Set <p>输出 token 数。</p>
     * @param OutputToken <p>输出 token 数。</p>
     */
    public void setOutputToken(Long OutputToken) {
        this.OutputToken = OutputToken;
    }

    /**
     * Get <p>总 token 数。</p> 
     * @return TotalToken <p>总 token 数。</p>
     */
    public Long getTotalToken() {
        return this.TotalToken;
    }

    /**
     * Set <p>总 token 数。</p>
     * @param TotalToken <p>总 token 数。</p>
     */
    public void setTotalToken(Long TotalToken) {
        this.TotalToken = TotalToken;
    }

    /**
     * Get <p>未命中缓存输入消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul> 
     * @return InputQuota <p>未命中缓存输入消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public String getInputQuota() {
        return this.InputQuota;
    }

    /**
     * Set <p>未命中缓存输入消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     * @param InputQuota <p>未命中缓存输入消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public void setInputQuota(String InputQuota) {
        this.InputQuota = InputQuota;
    }

    /**
     * Get <p>缓存消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul> 
     * @return CacheQuota <p>缓存消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public String getCacheQuota() {
        return this.CacheQuota;
    }

    /**
     * Set <p>缓存消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     * @param CacheQuota <p>缓存消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public void setCacheQuota(String CacheQuota) {
        this.CacheQuota = CacheQuota;
    }

    /**
     * Get <p>输出消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul> 
     * @return OutputQuota <p>输出消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public String getOutputQuota() {
        return this.OutputQuota;
    }

    /**
     * Set <p>输出消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     * @param OutputQuota <p>输出消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public void setOutputQuota(String OutputQuota) {
        this.OutputQuota = OutputQuota;
    }

    /**
     * Get <p>总消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul> 
     * @return TotalQuota <p>总消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public String getTotalQuota() {
        return this.TotalQuota;
    }

    /**
     * Set <p>总消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     * @param TotalQuota <p>总消耗额度。单位说明如下：</p><ul><li>套餐类型为专业套餐（enterprise），单位取值为积分；</li><li>套餐类型轻享套餐（enterprise-auto），单位取值为 token。</li></ul>
     */
    public void setTotalQuota(String TotalQuota) {
        this.TotalQuota = TotalQuota;
    }

    /**
     * Get <p>协议类型，如 /plan/v3/chat/completions</p> 
     * @return Protocol <p>协议类型，如 /plan/v3/chat/completions</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>协议类型，如 /plan/v3/chat/completions</p>
     * @param Protocol <p>协议类型，如 /plan/v3/chat/completions</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>客户端会话标识（X-Session-ID 原值，≤256 字节）</p> 
     * @return SessionId <p>客户端会话标识（X-Session-ID 原值，≤256 字节）</p>
     */
    public String getSessionId() {
        return this.SessionId;
    }

    /**
     * Set <p>客户端会话标识（X-Session-ID 原值，≤256 字节）</p>
     * @param SessionId <p>客户端会话标识（X-Session-ID 原值，≤256 字节）</p>
     */
    public void setSessionId(String SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get <p>写缓存（5 分钟 TTL）积分</p> 
     * @return CacheWrite5mQuota <p>写缓存（5 分钟 TTL）积分</p>
     */
    public String getCacheWrite5mQuota() {
        return this.CacheWrite5mQuota;
    }

    /**
     * Set <p>写缓存（5 分钟 TTL）积分</p>
     * @param CacheWrite5mQuota <p>写缓存（5 分钟 TTL）积分</p>
     */
    public void setCacheWrite5mQuota(String CacheWrite5mQuota) {
        this.CacheWrite5mQuota = CacheWrite5mQuota;
    }

    /**
     * Get <p>写缓存（1 小时 TTL）积分</p> 
     * @return CacheWrite1hQuota <p>写缓存（1 小时 TTL）积分</p>
     */
    public String getCacheWrite1hQuota() {
        return this.CacheWrite1hQuota;
    }

    /**
     * Set <p>写缓存（1 小时 TTL）积分</p>
     * @param CacheWrite1hQuota <p>写缓存（1 小时 TTL）积分</p>
     */
    public void setCacheWrite1hQuota(String CacheWrite1hQuota) {
        this.CacheWrite1hQuota = CacheWrite1hQuota;
    }

    /**
     * Get <p>写缓存（5 分钟 TTL）token 数。</p> 
     * @return CacheWrite5mToken <p>写缓存（5 分钟 TTL）token 数。</p>
     */
    public Long getCacheWrite5mToken() {
        return this.CacheWrite5mToken;
    }

    /**
     * Set <p>写缓存（5 分钟 TTL）token 数。</p>
     * @param CacheWrite5mToken <p>写缓存（5 分钟 TTL）token 数。</p>
     */
    public void setCacheWrite5mToken(Long CacheWrite5mToken) {
        this.CacheWrite5mToken = CacheWrite5mToken;
    }

    /**
     * Get <p>写缓存（1 小时 TTL）token 数。</p> 
     * @return CacheWrite1hToken <p>写缓存（1 小时 TTL）token 数。</p>
     */
    public Long getCacheWrite1hToken() {
        return this.CacheWrite1hToken;
    }

    /**
     * Set <p>写缓存（1 小时 TTL）token 数。</p>
     * @param CacheWrite1hToken <p>写缓存（1 小时 TTL）token 数。</p>
     */
    public void setCacheWrite1hToken(Long CacheWrite1hToken) {
        this.CacheWrite1hToken = CacheWrite1hToken;
    }

    public UsageDetailItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UsageDetailItem(UsageDetailItem source) {
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.ApiKeyName != null) {
            this.ApiKeyName = new String(source.ApiKeyName);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
        if (source.RequestTime != null) {
            this.RequestTime = new String(source.RequestTime);
        }
        if (source.InputToken != null) {
            this.InputToken = new Long(source.InputToken);
        }
        if (source.CacheToken != null) {
            this.CacheToken = new Long(source.CacheToken);
        }
        if (source.OutputToken != null) {
            this.OutputToken = new Long(source.OutputToken);
        }
        if (source.TotalToken != null) {
            this.TotalToken = new Long(source.TotalToken);
        }
        if (source.InputQuota != null) {
            this.InputQuota = new String(source.InputQuota);
        }
        if (source.CacheQuota != null) {
            this.CacheQuota = new String(source.CacheQuota);
        }
        if (source.OutputQuota != null) {
            this.OutputQuota = new String(source.OutputQuota);
        }
        if (source.TotalQuota != null) {
            this.TotalQuota = new String(source.TotalQuota);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.SessionId != null) {
            this.SessionId = new String(source.SessionId);
        }
        if (source.CacheWrite5mQuota != null) {
            this.CacheWrite5mQuota = new String(source.CacheWrite5mQuota);
        }
        if (source.CacheWrite1hQuota != null) {
            this.CacheWrite1hQuota = new String(source.CacheWrite1hQuota);
        }
        if (source.CacheWrite5mToken != null) {
            this.CacheWrite5mToken = new Long(source.CacheWrite5mToken);
        }
        if (source.CacheWrite1hToken != null) {
            this.CacheWrite1hToken = new Long(source.CacheWrite1hToken);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamSimple(map, prefix + "ApiKeyName", this.ApiKeyName);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);
        this.setParamSimple(map, prefix + "RequestTime", this.RequestTime);
        this.setParamSimple(map, prefix + "InputToken", this.InputToken);
        this.setParamSimple(map, prefix + "CacheToken", this.CacheToken);
        this.setParamSimple(map, prefix + "OutputToken", this.OutputToken);
        this.setParamSimple(map, prefix + "TotalToken", this.TotalToken);
        this.setParamSimple(map, prefix + "InputQuota", this.InputQuota);
        this.setParamSimple(map, prefix + "CacheQuota", this.CacheQuota);
        this.setParamSimple(map, prefix + "OutputQuota", this.OutputQuota);
        this.setParamSimple(map, prefix + "TotalQuota", this.TotalQuota);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "CacheWrite5mQuota", this.CacheWrite5mQuota);
        this.setParamSimple(map, prefix + "CacheWrite1hQuota", this.CacheWrite1hQuota);
        this.setParamSimple(map, prefix + "CacheWrite5mToken", this.CacheWrite5mToken);
        this.setParamSimple(map, prefix + "CacheWrite1hToken", this.CacheWrite1hToken);

    }
}

