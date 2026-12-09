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

public class ModifyAirflowDagSourceRequest extends AbstractModel {

    /**
    * <p>实例id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>dag目录源</p>
    */
    @SerializedName("DagSource")
    @Expose
    private AirflowDagSourceInput DagSource;

    /**
    * <p>dag目录凭证</p>
    */
    @SerializedName("Credential")
    @Expose
    private AirflowGitCredentialInput Credential;

    /**
     * Get <p>实例id</p> 
     * @return InstanceId <p>实例id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例id</p>
     * @param InstanceId <p>实例id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>dag目录源</p> 
     * @return DagSource <p>dag目录源</p>
     */
    public AirflowDagSourceInput getDagSource() {
        return this.DagSource;
    }

    /**
     * Set <p>dag目录源</p>
     * @param DagSource <p>dag目录源</p>
     */
    public void setDagSource(AirflowDagSourceInput DagSource) {
        this.DagSource = DagSource;
    }

    /**
     * Get <p>dag目录凭证</p> 
     * @return Credential <p>dag目录凭证</p>
     */
    public AirflowGitCredentialInput getCredential() {
        return this.Credential;
    }

    /**
     * Set <p>dag目录凭证</p>
     * @param Credential <p>dag目录凭证</p>
     */
    public void setCredential(AirflowGitCredentialInput Credential) {
        this.Credential = Credential;
    }

    public ModifyAirflowDagSourceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAirflowDagSourceRequest(ModifyAirflowDagSourceRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.DagSource != null) {
            this.DagSource = new AirflowDagSourceInput(source.DagSource);
        }
        if (source.Credential != null) {
            this.Credential = new AirflowGitCredentialInput(source.Credential);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamObj(map, prefix + "DagSource.", this.DagSource);
        this.setParamObj(map, prefix + "Credential.", this.Credential);

    }
}

