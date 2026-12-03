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
package com.tencentcloudapi.alb.v20251030.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CorsConfig extends AbstractModel {

    /**
    * <p>允许的访问来源列表，支持*或单个或多个值，单个值需以http://或https://开头</p>
    */
    @SerializedName("AllowOrigin")
    @Expose
    private String [] AllowOrigin;

    /**
    * <p>允许的 HTTP 方法，取值：GET，POST，PUT，DELETE，HEAD，OPTIONS，PATCH。</p>
    */
    @SerializedName("AllowMethods")
    @Expose
    private String [] AllowMethods;

    /**
    * <p>允许跨域的Header列表，支持*或单个、多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度 32 个字符</p>
    */
    @SerializedName("AllowHeaders")
    @Expose
    private String [] AllowHeaders;

    /**
    * <p>允许暴露的 Header，支持*或单个或多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度32 个字符</p>
    */
    @SerializedName("ExposeHeaders")
    @Expose
    private String [] ExposeHeaders;

    /**
    * <p>否允许携带凭证信息。</p><p>枚举值：</p><ul><li>on： 是</li><li>off： 否</li></ul>
    */
    @SerializedName("AllowCredentials")
    @Expose
    private String AllowCredentials;

    /**
    * <p>预检请求最大缓存时间</p><p>取值范围：[0, 2592000]</p><p>单位：秒</p>
    */
    @SerializedName("MaxAge")
    @Expose
    private Long MaxAge;

    /**
     * Get <p>允许的访问来源列表，支持*或单个或多个值，单个值需以http://或https://开头</p> 
     * @return AllowOrigin <p>允许的访问来源列表，支持*或单个或多个值，单个值需以http://或https://开头</p>
     */
    public String [] getAllowOrigin() {
        return this.AllowOrigin;
    }

    /**
     * Set <p>允许的访问来源列表，支持*或单个或多个值，单个值需以http://或https://开头</p>
     * @param AllowOrigin <p>允许的访问来源列表，支持*或单个或多个值，单个值需以http://或https://开头</p>
     */
    public void setAllowOrigin(String [] AllowOrigin) {
        this.AllowOrigin = AllowOrigin;
    }

    /**
     * Get <p>允许的 HTTP 方法，取值：GET，POST，PUT，DELETE，HEAD，OPTIONS，PATCH。</p> 
     * @return AllowMethods <p>允许的 HTTP 方法，取值：GET，POST，PUT，DELETE，HEAD，OPTIONS，PATCH。</p>
     */
    public String [] getAllowMethods() {
        return this.AllowMethods;
    }

    /**
     * Set <p>允许的 HTTP 方法，取值：GET，POST，PUT，DELETE，HEAD，OPTIONS，PATCH。</p>
     * @param AllowMethods <p>允许的 HTTP 方法，取值：GET，POST，PUT，DELETE，HEAD，OPTIONS，PATCH。</p>
     */
    public void setAllowMethods(String [] AllowMethods) {
        this.AllowMethods = AllowMethods;
    }

    /**
     * Get <p>允许跨域的Header列表，支持*或单个、多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度 32 个字符</p> 
     * @return AllowHeaders <p>允许跨域的Header列表，支持*或单个、多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度 32 个字符</p>
     */
    public String [] getAllowHeaders() {
        return this.AllowHeaders;
    }

    /**
     * Set <p>允许跨域的Header列表，支持*或单个、多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度 32 个字符</p>
     * @param AllowHeaders <p>允许跨域的Header列表，支持*或单个、多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度 32 个字符</p>
     */
    public void setAllowHeaders(String [] AllowHeaders) {
        this.AllowHeaders = AllowHeaders;
    }

    /**
     * Get <p>允许暴露的 Header，支持*或单个或多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度32 个字符</p> 
     * @return ExposeHeaders <p>允许暴露的 Header，支持*或单个或多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度32 个字符</p>
     */
    public String [] getExposeHeaders() {
        return this.ExposeHeaders;
    }

    /**
     * Set <p>允许暴露的 Header，支持*或单个或多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度32 个字符</p>
     * @param ExposeHeaders <p>允许暴露的 Header，支持*或单个或多个值，单个值允许大小写字母、数字，不在首尾的下划线（_）和短划线（-），最大长度32 个字符</p>
     */
    public void setExposeHeaders(String [] ExposeHeaders) {
        this.ExposeHeaders = ExposeHeaders;
    }

    /**
     * Get <p>否允许携带凭证信息。</p><p>枚举值：</p><ul><li>on： 是</li><li>off： 否</li></ul> 
     * @return AllowCredentials <p>否允许携带凭证信息。</p><p>枚举值：</p><ul><li>on： 是</li><li>off： 否</li></ul>
     */
    public String getAllowCredentials() {
        return this.AllowCredentials;
    }

    /**
     * Set <p>否允许携带凭证信息。</p><p>枚举值：</p><ul><li>on： 是</li><li>off： 否</li></ul>
     * @param AllowCredentials <p>否允许携带凭证信息。</p><p>枚举值：</p><ul><li>on： 是</li><li>off： 否</li></ul>
     */
    public void setAllowCredentials(String AllowCredentials) {
        this.AllowCredentials = AllowCredentials;
    }

    /**
     * Get <p>预检请求最大缓存时间</p><p>取值范围：[0, 2592000]</p><p>单位：秒</p> 
     * @return MaxAge <p>预检请求最大缓存时间</p><p>取值范围：[0, 2592000]</p><p>单位：秒</p>
     */
    public Long getMaxAge() {
        return this.MaxAge;
    }

    /**
     * Set <p>预检请求最大缓存时间</p><p>取值范围：[0, 2592000]</p><p>单位：秒</p>
     * @param MaxAge <p>预检请求最大缓存时间</p><p>取值范围：[0, 2592000]</p><p>单位：秒</p>
     */
    public void setMaxAge(Long MaxAge) {
        this.MaxAge = MaxAge;
    }

    public CorsConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CorsConfig(CorsConfig source) {
        if (source.AllowOrigin != null) {
            this.AllowOrigin = new String[source.AllowOrigin.length];
            for (int i = 0; i < source.AllowOrigin.length; i++) {
                this.AllowOrigin[i] = new String(source.AllowOrigin[i]);
            }
        }
        if (source.AllowMethods != null) {
            this.AllowMethods = new String[source.AllowMethods.length];
            for (int i = 0; i < source.AllowMethods.length; i++) {
                this.AllowMethods[i] = new String(source.AllowMethods[i]);
            }
        }
        if (source.AllowHeaders != null) {
            this.AllowHeaders = new String[source.AllowHeaders.length];
            for (int i = 0; i < source.AllowHeaders.length; i++) {
                this.AllowHeaders[i] = new String(source.AllowHeaders[i]);
            }
        }
        if (source.ExposeHeaders != null) {
            this.ExposeHeaders = new String[source.ExposeHeaders.length];
            for (int i = 0; i < source.ExposeHeaders.length; i++) {
                this.ExposeHeaders[i] = new String(source.ExposeHeaders[i]);
            }
        }
        if (source.AllowCredentials != null) {
            this.AllowCredentials = new String(source.AllowCredentials);
        }
        if (source.MaxAge != null) {
            this.MaxAge = new Long(source.MaxAge);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "AllowOrigin.", this.AllowOrigin);
        this.setParamArraySimple(map, prefix + "AllowMethods.", this.AllowMethods);
        this.setParamArraySimple(map, prefix + "AllowHeaders.", this.AllowHeaders);
        this.setParamArraySimple(map, prefix + "ExposeHeaders.", this.ExposeHeaders);
        this.setParamSimple(map, prefix + "AllowCredentials", this.AllowCredentials);
        this.setParamSimple(map, prefix + "MaxAge", this.MaxAge);

    }
}

