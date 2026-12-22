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

public class ImageRegistryNetworkConfig extends AbstractModel {

    /**
    * <p>镜像仓库所在vpc，ImageRegistryNetworkConfig 非空时必填</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>镜像仓库所在subnet，ImageRegistryNetworkConfig 非空时必填</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>可以访问镜像仓库的安全组，ImageRegistryNetworkConfig 非空时必填</p>
    */
    @SerializedName("SecurityGroupId")
    @Expose
    private String SecurityGroupId;

    /**
     * Get <p>镜像仓库所在vpc，ImageRegistryNetworkConfig 非空时必填</p> 
     * @return VpcId <p>镜像仓库所在vpc，ImageRegistryNetworkConfig 非空时必填</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>镜像仓库所在vpc，ImageRegistryNetworkConfig 非空时必填</p>
     * @param VpcId <p>镜像仓库所在vpc，ImageRegistryNetworkConfig 非空时必填</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>镜像仓库所在subnet，ImageRegistryNetworkConfig 非空时必填</p> 
     * @return SubnetId <p>镜像仓库所在subnet，ImageRegistryNetworkConfig 非空时必填</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>镜像仓库所在subnet，ImageRegistryNetworkConfig 非空时必填</p>
     * @param SubnetId <p>镜像仓库所在subnet，ImageRegistryNetworkConfig 非空时必填</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>可以访问镜像仓库的安全组，ImageRegistryNetworkConfig 非空时必填</p> 
     * @return SecurityGroupId <p>可以访问镜像仓库的安全组，ImageRegistryNetworkConfig 非空时必填</p>
     */
    public String getSecurityGroupId() {
        return this.SecurityGroupId;
    }

    /**
     * Set <p>可以访问镜像仓库的安全组，ImageRegistryNetworkConfig 非空时必填</p>
     * @param SecurityGroupId <p>可以访问镜像仓库的安全组，ImageRegistryNetworkConfig 非空时必填</p>
     */
    public void setSecurityGroupId(String SecurityGroupId) {
        this.SecurityGroupId = SecurityGroupId;
    }

    public ImageRegistryNetworkConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImageRegistryNetworkConfig(ImageRegistryNetworkConfig source) {
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.SecurityGroupId != null) {
            this.SecurityGroupId = new String(source.SecurityGroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "SecurityGroupId", this.SecurityGroupId);

    }
}

