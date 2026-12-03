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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateAccessCertRequest extends AbstractModel {

    /**
    * <p>访问凭证ID</p>
    */
    @SerializedName("CertId")
    @Expose
    private String CertId;

    /**
    * <p>访问凭证描述</p>
    */
    @SerializedName("CertDesc")
    @Expose
    private String CertDesc;

    /**
     * Get <p>访问凭证ID</p> 
     * @return CertId <p>访问凭证ID</p>
     */
    public String getCertId() {
        return this.CertId;
    }

    /**
     * Set <p>访问凭证ID</p>
     * @param CertId <p>访问凭证ID</p>
     */
    public void setCertId(String CertId) {
        this.CertId = CertId;
    }

    /**
     * Get <p>访问凭证描述</p> 
     * @return CertDesc <p>访问凭证描述</p>
     */
    public String getCertDesc() {
        return this.CertDesc;
    }

    /**
     * Set <p>访问凭证描述</p>
     * @param CertDesc <p>访问凭证描述</p>
     */
    public void setCertDesc(String CertDesc) {
        this.CertDesc = CertDesc;
    }

    public UpdateAccessCertRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateAccessCertRequest(UpdateAccessCertRequest source) {
        if (source.CertId != null) {
            this.CertId = new String(source.CertId);
        }
        if (source.CertDesc != null) {
            this.CertDesc = new String(source.CertDesc);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CertId", this.CertId);
        this.setParamSimple(map, prefix + "CertDesc", this.CertDesc);

    }
}

