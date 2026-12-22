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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ImageRegistryConfig extends AbstractModel {

    /**
    * <p>registry 凭证资源 ID，作为唯一 credential 字段</p>
    */
    @SerializedName("CredentialId")
    @Expose
    private String CredentialId;

    /**
    * <p>registry 只能通过用户 VPC 访问时传入</p>
    */
    @SerializedName("NetworkConfig")
    @Expose
    private ImageRegistryNetworkConfig NetworkConfig;

    /**
     * Get <p>registry 凭证资源 ID，作为唯一 credential 字段</p> 
     * @return CredentialId <p>registry 凭证资源 ID，作为唯一 credential 字段</p>
     */
    public String getCredentialId() {
        return this.CredentialId;
    }

    /**
     * Set <p>registry 凭证资源 ID，作为唯一 credential 字段</p>
     * @param CredentialId <p>registry 凭证资源 ID，作为唯一 credential 字段</p>
     */
    public void setCredentialId(String CredentialId) {
        this.CredentialId = CredentialId;
    }

    /**
     * Get <p>registry 只能通过用户 VPC 访问时传入</p> 
     * @return NetworkConfig <p>registry 只能通过用户 VPC 访问时传入</p>
     */
    public ImageRegistryNetworkConfig getNetworkConfig() {
        return this.NetworkConfig;
    }

    /**
     * Set <p>registry 只能通过用户 VPC 访问时传入</p>
     * @param NetworkConfig <p>registry 只能通过用户 VPC 访问时传入</p>
     */
    public void setNetworkConfig(ImageRegistryNetworkConfig NetworkConfig) {
        this.NetworkConfig = NetworkConfig;
    }

    public ImageRegistryConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImageRegistryConfig(ImageRegistryConfig source) {
        if (source.CredentialId != null) {
            this.CredentialId = new String(source.CredentialId);
        }
        if (source.NetworkConfig != null) {
            this.NetworkConfig = new ImageRegistryNetworkConfig(source.NetworkConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CredentialId", this.CredentialId);
        this.setParamObj(map, prefix + "NetworkConfig.", this.NetworkConfig);

    }
}

