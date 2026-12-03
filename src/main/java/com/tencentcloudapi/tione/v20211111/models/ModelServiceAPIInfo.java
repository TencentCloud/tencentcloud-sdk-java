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

public class ModelServiceAPIInfo extends AbstractModel {

    /**
    * 服务组ID
    */
    @SerializedName("ServiceGroupId")
    @Expose
    private String ServiceGroupId;

    /**
    * 服务组名称
    */
    @SerializedName("ServiceGroupName")
    @Expose
    private String ServiceGroupName;

    /**
    * 服务ID
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * 服务版本
    */
    @SerializedName("ServiceVersion")
    @Expose
    private String ServiceVersion;

    /**
    * URL前缀
    */
    @SerializedName("URLPrefix")
    @Expose
    private String URLPrefix;

    /**
    * 路径后缀
    */
    @SerializedName("PathSuffix")
    @Expose
    private String PathSuffix;

    /**
    * 鉴权Token
    */
    @SerializedName("AuthToken")
    @Expose
    private String AuthToken;

    /**
     * Get 服务组ID 
     * @return ServiceGroupId 服务组ID
     */
    public String getServiceGroupId() {
        return this.ServiceGroupId;
    }

    /**
     * Set 服务组ID
     * @param ServiceGroupId 服务组ID
     */
    public void setServiceGroupId(String ServiceGroupId) {
        this.ServiceGroupId = ServiceGroupId;
    }

    /**
     * Get 服务组名称 
     * @return ServiceGroupName 服务组名称
     */
    public String getServiceGroupName() {
        return this.ServiceGroupName;
    }

    /**
     * Set 服务组名称
     * @param ServiceGroupName 服务组名称
     */
    public void setServiceGroupName(String ServiceGroupName) {
        this.ServiceGroupName = ServiceGroupName;
    }

    /**
     * Get 服务ID 
     * @return ServiceId 服务ID
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set 服务ID
     * @param ServiceId 服务ID
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get 服务版本 
     * @return ServiceVersion 服务版本
     */
    public String getServiceVersion() {
        return this.ServiceVersion;
    }

    /**
     * Set 服务版本
     * @param ServiceVersion 服务版本
     */
    public void setServiceVersion(String ServiceVersion) {
        this.ServiceVersion = ServiceVersion;
    }

    /**
     * Get URL前缀 
     * @return URLPrefix URL前缀
     */
    public String getURLPrefix() {
        return this.URLPrefix;
    }

    /**
     * Set URL前缀
     * @param URLPrefix URL前缀
     */
    public void setURLPrefix(String URLPrefix) {
        this.URLPrefix = URLPrefix;
    }

    /**
     * Get 路径后缀 
     * @return PathSuffix 路径后缀
     */
    public String getPathSuffix() {
        return this.PathSuffix;
    }

    /**
     * Set 路径后缀
     * @param PathSuffix 路径后缀
     */
    public void setPathSuffix(String PathSuffix) {
        this.PathSuffix = PathSuffix;
    }

    /**
     * Get 鉴权Token 
     * @return AuthToken 鉴权Token
     */
    public String getAuthToken() {
        return this.AuthToken;
    }

    /**
     * Set 鉴权Token
     * @param AuthToken 鉴权Token
     */
    public void setAuthToken(String AuthToken) {
        this.AuthToken = AuthToken;
    }

    public ModelServiceAPIInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelServiceAPIInfo(ModelServiceAPIInfo source) {
        if (source.ServiceGroupId != null) {
            this.ServiceGroupId = new String(source.ServiceGroupId);
        }
        if (source.ServiceGroupName != null) {
            this.ServiceGroupName = new String(source.ServiceGroupName);
        }
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.ServiceVersion != null) {
            this.ServiceVersion = new String(source.ServiceVersion);
        }
        if (source.URLPrefix != null) {
            this.URLPrefix = new String(source.URLPrefix);
        }
        if (source.PathSuffix != null) {
            this.PathSuffix = new String(source.PathSuffix);
        }
        if (source.AuthToken != null) {
            this.AuthToken = new String(source.AuthToken);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceGroupId", this.ServiceGroupId);
        this.setParamSimple(map, prefix + "ServiceGroupName", this.ServiceGroupName);
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "ServiceVersion", this.ServiceVersion);
        this.setParamSimple(map, prefix + "URLPrefix", this.URLPrefix);
        this.setParamSimple(map, prefix + "PathSuffix", this.PathSuffix);
        this.setParamSimple(map, prefix + "AuthToken", this.AuthToken);

    }
}

