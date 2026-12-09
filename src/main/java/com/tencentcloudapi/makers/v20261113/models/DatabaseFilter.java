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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DatabaseFilter extends AbstractModel {

    /**
    * <p>库名前缀匹配，LIKE 通配符已转义。最长 64</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>精确匹配。CREATING、READY、MIGRATING、DELETING、FAILED。不接受 DELETED</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>库地域精确匹配。ap-guangzhou、ap-singapore</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>站点精确匹配。最长 64</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
     * Get <p>库名前缀匹配，LIKE 通配符已转义。最长 64</p> 
     * @return Name <p>库名前缀匹配，LIKE 通配符已转义。最长 64</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>库名前缀匹配，LIKE 通配符已转义。最长 64</p>
     * @param Name <p>库名前缀匹配，LIKE 通配符已转义。最长 64</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>精确匹配。CREATING、READY、MIGRATING、DELETING、FAILED。不接受 DELETED</p> 
     * @return Status <p>精确匹配。CREATING、READY、MIGRATING、DELETING、FAILED。不接受 DELETED</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>精确匹配。CREATING、READY、MIGRATING、DELETING、FAILED。不接受 DELETED</p>
     * @param Status <p>精确匹配。CREATING、READY、MIGRATING、DELETING、FAILED。不接受 DELETED</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>库地域精确匹配。ap-guangzhou、ap-singapore</p> 
     * @return Region <p>库地域精确匹配。ap-guangzhou、ap-singapore</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>库地域精确匹配。ap-guangzhou、ap-singapore</p>
     * @param Region <p>库地域精确匹配。ap-guangzhou、ap-singapore</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>站点精确匹配。最长 64</p> 
     * @return ZoneId <p>站点精确匹配。最长 64</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>站点精确匹配。最长 64</p>
     * @param ZoneId <p>站点精确匹配。最长 64</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    public DatabaseFilter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DatabaseFilter(DatabaseFilter source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);

    }
}

