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

public class TCQASoftware extends AbstractModel {

    /**
    * <p>软件名称</p>
    */
    @SerializedName("SoftName")
    @Expose
    private String SoftName;

    /**
    * <p>加速空间ID</p>
    */
    @SerializedName("SpaceId")
    @Expose
    private String SpaceId;

    /**
    * <p>加速空间名称</p>
    */
    @SerializedName("SpaceName")
    @Expose
    private String SpaceName;

    /**
    * <p>容量大小</p>
    */
    @SerializedName("Capacity")
    @Expose
    private Long Capacity;

    /**
     * Get <p>软件名称</p> 
     * @return SoftName <p>软件名称</p>
     */
    public String getSoftName() {
        return this.SoftName;
    }

    /**
     * Set <p>软件名称</p>
     * @param SoftName <p>软件名称</p>
     */
    public void setSoftName(String SoftName) {
        this.SoftName = SoftName;
    }

    /**
     * Get <p>加速空间ID</p> 
     * @return SpaceId <p>加速空间ID</p>
     */
    public String getSpaceId() {
        return this.SpaceId;
    }

    /**
     * Set <p>加速空间ID</p>
     * @param SpaceId <p>加速空间ID</p>
     */
    public void setSpaceId(String SpaceId) {
        this.SpaceId = SpaceId;
    }

    /**
     * Get <p>加速空间名称</p> 
     * @return SpaceName <p>加速空间名称</p>
     */
    public String getSpaceName() {
        return this.SpaceName;
    }

    /**
     * Set <p>加速空间名称</p>
     * @param SpaceName <p>加速空间名称</p>
     */
    public void setSpaceName(String SpaceName) {
        this.SpaceName = SpaceName;
    }

    /**
     * Get <p>容量大小</p> 
     * @return Capacity <p>容量大小</p>
     */
    public Long getCapacity() {
        return this.Capacity;
    }

    /**
     * Set <p>容量大小</p>
     * @param Capacity <p>容量大小</p>
     */
    public void setCapacity(Long Capacity) {
        this.Capacity = Capacity;
    }

    public TCQASoftware() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TCQASoftware(TCQASoftware source) {
        if (source.SoftName != null) {
            this.SoftName = new String(source.SoftName);
        }
        if (source.SpaceId != null) {
            this.SpaceId = new String(source.SpaceId);
        }
        if (source.SpaceName != null) {
            this.SpaceName = new String(source.SpaceName);
        }
        if (source.Capacity != null) {
            this.Capacity = new Long(source.Capacity);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SoftName", this.SoftName);
        this.setParamSimple(map, prefix + "SpaceId", this.SpaceId);
        this.setParamSimple(map, prefix + "SpaceName", this.SpaceName);
        this.setParamSimple(map, prefix + "Capacity", this.Capacity);

    }
}

