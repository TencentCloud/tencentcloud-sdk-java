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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ThirdPartyAPIInfo extends AbstractModel {

    /**
    * 第三方URL
    */
    @SerializedName("URL")
    @Expose
    private String URL;

    /**
    * 评测第三方服务鉴权HTTP Header信息
    */
    @SerializedName("AuthorizationHTTPHeader")
    @Expose
    private AuthorizationHTTPHeader AuthorizationHTTPHeader;

    /**
    * 调用对话补全的 Path
    */
    @SerializedName("PathSuffix")
    @Expose
    private String PathSuffix;

    /**
     * Get 第三方URL 
     * @return URL 第三方URL
     */
    public String getURL() {
        return this.URL;
    }

    /**
     * Set 第三方URL
     * @param URL 第三方URL
     */
    public void setURL(String URL) {
        this.URL = URL;
    }

    /**
     * Get 评测第三方服务鉴权HTTP Header信息 
     * @return AuthorizationHTTPHeader 评测第三方服务鉴权HTTP Header信息
     */
    public AuthorizationHTTPHeader getAuthorizationHTTPHeader() {
        return this.AuthorizationHTTPHeader;
    }

    /**
     * Set 评测第三方服务鉴权HTTP Header信息
     * @param AuthorizationHTTPHeader 评测第三方服务鉴权HTTP Header信息
     */
    public void setAuthorizationHTTPHeader(AuthorizationHTTPHeader AuthorizationHTTPHeader) {
        this.AuthorizationHTTPHeader = AuthorizationHTTPHeader;
    }

    /**
     * Get 调用对话补全的 Path 
     * @return PathSuffix 调用对话补全的 Path
     */
    public String getPathSuffix() {
        return this.PathSuffix;
    }

    /**
     * Set 调用对话补全的 Path
     * @param PathSuffix 调用对话补全的 Path
     */
    public void setPathSuffix(String PathSuffix) {
        this.PathSuffix = PathSuffix;
    }

    public ThirdPartyAPIInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ThirdPartyAPIInfo(ThirdPartyAPIInfo source) {
        if (source.URL != null) {
            this.URL = new String(source.URL);
        }
        if (source.AuthorizationHTTPHeader != null) {
            this.AuthorizationHTTPHeader = new AuthorizationHTTPHeader(source.AuthorizationHTTPHeader);
        }
        if (source.PathSuffix != null) {
            this.PathSuffix = new String(source.PathSuffix);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "URL", this.URL);
        this.setParamObj(map, prefix + "AuthorizationHTTPHeader.", this.AuthorizationHTTPHeader);
        this.setParamSimple(map, prefix + "PathSuffix", this.PathSuffix);

    }
}

