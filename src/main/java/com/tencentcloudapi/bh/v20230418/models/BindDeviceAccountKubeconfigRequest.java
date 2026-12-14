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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BindDeviceAccountKubeconfigRequest extends AbstractModel {

    /**
    * <p>容器账号Id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>容器账号凭据</p>
    */
    @SerializedName("Kubeconfig")
    @Expose
    private String Kubeconfig;

    /**
    * <p>托管维度（未使用）</p>
    */
    @SerializedName("ManageDimension")
    @Expose
    private Long ManageDimension;

    /**
     * Get <p>容器账号Id</p> 
     * @return Id <p>容器账号Id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>容器账号Id</p>
     * @param Id <p>容器账号Id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>容器账号凭据</p> 
     * @return Kubeconfig <p>容器账号凭据</p>
     */
    public String getKubeconfig() {
        return this.Kubeconfig;
    }

    /**
     * Set <p>容器账号凭据</p>
     * @param Kubeconfig <p>容器账号凭据</p>
     */
    public void setKubeconfig(String Kubeconfig) {
        this.Kubeconfig = Kubeconfig;
    }

    /**
     * Get <p>托管维度（未使用）</p> 
     * @return ManageDimension <p>托管维度（未使用）</p>
     */
    public Long getManageDimension() {
        return this.ManageDimension;
    }

    /**
     * Set <p>托管维度（未使用）</p>
     * @param ManageDimension <p>托管维度（未使用）</p>
     */
    public void setManageDimension(Long ManageDimension) {
        this.ManageDimension = ManageDimension;
    }

    public BindDeviceAccountKubeconfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BindDeviceAccountKubeconfigRequest(BindDeviceAccountKubeconfigRequest source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Kubeconfig != null) {
            this.Kubeconfig = new String(source.Kubeconfig);
        }
        if (source.ManageDimension != null) {
            this.ManageDimension = new Long(source.ManageDimension);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Kubeconfig", this.Kubeconfig);
        this.setParamSimple(map, prefix + "ManageDimension", this.ManageDimension);

    }
}

