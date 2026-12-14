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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ServiceCredential extends AbstractModel {

    /**
    * <p>服务</p>
    */
    @SerializedName("Service")
    @Expose
    private String Service;

    /**
    * <p>principal名称</p>
    */
    @SerializedName("Principal")
    @Expose
    private String Principal;

    /**
    * <p>keytab的下载地址</p>
    */
    @SerializedName("KeyTabUrl")
    @Expose
    private String KeyTabUrl;

    /**
    * <p>下载文件的md5</p>
    */
    @SerializedName("KeyTabMd5")
    @Expose
    private String KeyTabMd5;

    /**
    * <p>服务的principal</p>
    */
    @SerializedName("HttpPrincipal")
    @Expose
    private String HttpPrincipal;

    /**
     * Get <p>服务</p> 
     * @return Service <p>服务</p>
     */
    public String getService() {
        return this.Service;
    }

    /**
     * Set <p>服务</p>
     * @param Service <p>服务</p>
     */
    public void setService(String Service) {
        this.Service = Service;
    }

    /**
     * Get <p>principal名称</p> 
     * @return Principal <p>principal名称</p>
     */
    public String getPrincipal() {
        return this.Principal;
    }

    /**
     * Set <p>principal名称</p>
     * @param Principal <p>principal名称</p>
     */
    public void setPrincipal(String Principal) {
        this.Principal = Principal;
    }

    /**
     * Get <p>keytab的下载地址</p> 
     * @return KeyTabUrl <p>keytab的下载地址</p>
     */
    public String getKeyTabUrl() {
        return this.KeyTabUrl;
    }

    /**
     * Set <p>keytab的下载地址</p>
     * @param KeyTabUrl <p>keytab的下载地址</p>
     */
    public void setKeyTabUrl(String KeyTabUrl) {
        this.KeyTabUrl = KeyTabUrl;
    }

    /**
     * Get <p>下载文件的md5</p> 
     * @return KeyTabMd5 <p>下载文件的md5</p>
     */
    public String getKeyTabMd5() {
        return this.KeyTabMd5;
    }

    /**
     * Set <p>下载文件的md5</p>
     * @param KeyTabMd5 <p>下载文件的md5</p>
     */
    public void setKeyTabMd5(String KeyTabMd5) {
        this.KeyTabMd5 = KeyTabMd5;
    }

    /**
     * Get <p>服务的principal</p> 
     * @return HttpPrincipal <p>服务的principal</p>
     */
    public String getHttpPrincipal() {
        return this.HttpPrincipal;
    }

    /**
     * Set <p>服务的principal</p>
     * @param HttpPrincipal <p>服务的principal</p>
     */
    public void setHttpPrincipal(String HttpPrincipal) {
        this.HttpPrincipal = HttpPrincipal;
    }

    public ServiceCredential() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ServiceCredential(ServiceCredential source) {
        if (source.Service != null) {
            this.Service = new String(source.Service);
        }
        if (source.Principal != null) {
            this.Principal = new String(source.Principal);
        }
        if (source.KeyTabUrl != null) {
            this.KeyTabUrl = new String(source.KeyTabUrl);
        }
        if (source.KeyTabMd5 != null) {
            this.KeyTabMd5 = new String(source.KeyTabMd5);
        }
        if (source.HttpPrincipal != null) {
            this.HttpPrincipal = new String(source.HttpPrincipal);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Service", this.Service);
        this.setParamSimple(map, prefix + "Principal", this.Principal);
        this.setParamSimple(map, prefix + "KeyTabUrl", this.KeyTabUrl);
        this.setParamSimple(map, prefix + "KeyTabMd5", this.KeyTabMd5);
        this.setParamSimple(map, prefix + "HttpPrincipal", this.HttpPrincipal);

    }
}

