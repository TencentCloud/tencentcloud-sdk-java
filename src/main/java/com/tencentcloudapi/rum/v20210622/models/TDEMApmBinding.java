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
package com.tencentcloudapi.rum.v20210622.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TDEMApmBinding extends AbstractModel {

    /**
    * <p>序号</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>apm实例所在的地域ID</p>
    */
    @SerializedName("ApmRegionId")
    @Expose
    private Long ApmRegionId;

    /**
    * <p>apm实例所在的地域</p>
    */
    @SerializedName("ApmRegion")
    @Expose
    private String ApmRegion;

    /**
    * <p>apm实例ID</p>
    */
    @SerializedName("ApmInstanceId")
    @Expose
    private String ApmInstanceId;

    /**
    * <p>apm实例名称</p>
    */
    @SerializedName("ApmInstanceName")
    @Expose
    private String ApmInstanceName;

    /**
     * Get <p>序号</p> 
     * @return Id <p>序号</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>序号</p>
     * @param Id <p>序号</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>apm实例所在的地域ID</p> 
     * @return ApmRegionId <p>apm实例所在的地域ID</p>
     */
    public Long getApmRegionId() {
        return this.ApmRegionId;
    }

    /**
     * Set <p>apm实例所在的地域ID</p>
     * @param ApmRegionId <p>apm实例所在的地域ID</p>
     */
    public void setApmRegionId(Long ApmRegionId) {
        this.ApmRegionId = ApmRegionId;
    }

    /**
     * Get <p>apm实例所在的地域</p> 
     * @return ApmRegion <p>apm实例所在的地域</p>
     */
    public String getApmRegion() {
        return this.ApmRegion;
    }

    /**
     * Set <p>apm实例所在的地域</p>
     * @param ApmRegion <p>apm实例所在的地域</p>
     */
    public void setApmRegion(String ApmRegion) {
        this.ApmRegion = ApmRegion;
    }

    /**
     * Get <p>apm实例ID</p> 
     * @return ApmInstanceId <p>apm实例ID</p>
     */
    public String getApmInstanceId() {
        return this.ApmInstanceId;
    }

    /**
     * Set <p>apm实例ID</p>
     * @param ApmInstanceId <p>apm实例ID</p>
     */
    public void setApmInstanceId(String ApmInstanceId) {
        this.ApmInstanceId = ApmInstanceId;
    }

    /**
     * Get <p>apm实例名称</p> 
     * @return ApmInstanceName <p>apm实例名称</p>
     */
    public String getApmInstanceName() {
        return this.ApmInstanceName;
    }

    /**
     * Set <p>apm实例名称</p>
     * @param ApmInstanceName <p>apm实例名称</p>
     */
    public void setApmInstanceName(String ApmInstanceName) {
        this.ApmInstanceName = ApmInstanceName;
    }

    public TDEMApmBinding() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TDEMApmBinding(TDEMApmBinding source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.ApmRegionId != null) {
            this.ApmRegionId = new Long(source.ApmRegionId);
        }
        if (source.ApmRegion != null) {
            this.ApmRegion = new String(source.ApmRegion);
        }
        if (source.ApmInstanceId != null) {
            this.ApmInstanceId = new String(source.ApmInstanceId);
        }
        if (source.ApmInstanceName != null) {
            this.ApmInstanceName = new String(source.ApmInstanceName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "ApmRegionId", this.ApmRegionId);
        this.setParamSimple(map, prefix + "ApmRegion", this.ApmRegion);
        this.setParamSimple(map, prefix + "ApmInstanceId", this.ApmInstanceId);
        this.setParamSimple(map, prefix + "ApmInstanceName", this.ApmInstanceName);

    }
}

