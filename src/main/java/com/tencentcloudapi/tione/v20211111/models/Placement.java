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

public class Placement extends AbstractModel {

    /**
    * <p>地域</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>项目Id</p>
    */
    @SerializedName("ProjectIdSet")
    @Expose
    private String ProjectIdSet;

    /**
    * <p>主机Id</p>
    */
    @SerializedName("HostIds")
    @Expose
    private String [] HostIds;

    /**
    * <p>主机ip</p>
    */
    @SerializedName("HostIp")
    @Expose
    private String HostIp;

    /**
    * <p>项目Id</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
     * Get <p>地域</p> 
     * @return Zone <p>地域</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>地域</p>
     * @param Zone <p>地域</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>项目Id</p> 
     * @return ProjectIdSet <p>项目Id</p>
     */
    public String getProjectIdSet() {
        return this.ProjectIdSet;
    }

    /**
     * Set <p>项目Id</p>
     * @param ProjectIdSet <p>项目Id</p>
     */
    public void setProjectIdSet(String ProjectIdSet) {
        this.ProjectIdSet = ProjectIdSet;
    }

    /**
     * Get <p>主机Id</p> 
     * @return HostIds <p>主机Id</p>
     */
    public String [] getHostIds() {
        return this.HostIds;
    }

    /**
     * Set <p>主机Id</p>
     * @param HostIds <p>主机Id</p>
     */
    public void setHostIds(String [] HostIds) {
        this.HostIds = HostIds;
    }

    /**
     * Get <p>主机ip</p> 
     * @return HostIp <p>主机ip</p>
     */
    public String getHostIp() {
        return this.HostIp;
    }

    /**
     * Set <p>主机ip</p>
     * @param HostIp <p>主机ip</p>
     */
    public void setHostIp(String HostIp) {
        this.HostIp = HostIp;
    }

    /**
     * Get <p>项目Id</p> 
     * @return ProjectId <p>项目Id</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目Id</p>
     * @param ProjectId <p>项目Id</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    public Placement() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Placement(Placement source) {
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.ProjectIdSet != null) {
            this.ProjectIdSet = new String(source.ProjectIdSet);
        }
        if (source.HostIds != null) {
            this.HostIds = new String[source.HostIds.length];
            for (int i = 0; i < source.HostIds.length; i++) {
                this.HostIds[i] = new String(source.HostIds[i]);
            }
        }
        if (source.HostIp != null) {
            this.HostIp = new String(source.HostIp);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "ProjectIdSet", this.ProjectIdSet);
        this.setParamArraySimple(map, prefix + "HostIds.", this.HostIds);
        this.setParamSimple(map, prefix + "HostIp", this.HostIp);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);

    }
}

