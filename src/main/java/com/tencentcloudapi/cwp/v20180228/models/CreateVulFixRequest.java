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
package com.tencentcloudapi.cwp.v20180228.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateVulFixRequest extends AbstractModel {

    /**
    * <p>漏洞对应要修复的主机列表</p>
    */
    @SerializedName("CreateVulFixTaskQuuids")
    @Expose
    private CreateVulFixTaskQuuids [] CreateVulFixTaskQuuids;

    /**
    * <p>快照保存天数，  0 天表示不创建快照。24小时没有快照的主机必须要创建快照才能修复</p>
    */
    @SerializedName("SaveDays")
    @Expose
    private Long SaveDays;

    /**
    * <p>快照名称</p>
    */
    @SerializedName("SnapshotName")
    @Expose
    private String SnapshotName;

    /**
    * <p>主机跳过快照并直接修复</p>
    */
    @SerializedName("SnapshotExceptionQuuids")
    @Expose
    private String [] SnapshotExceptionQuuids;

    /**
     * Get <p>漏洞对应要修复的主机列表</p> 
     * @return CreateVulFixTaskQuuids <p>漏洞对应要修复的主机列表</p>
     */
    public CreateVulFixTaskQuuids [] getCreateVulFixTaskQuuids() {
        return this.CreateVulFixTaskQuuids;
    }

    /**
     * Set <p>漏洞对应要修复的主机列表</p>
     * @param CreateVulFixTaskQuuids <p>漏洞对应要修复的主机列表</p>
     */
    public void setCreateVulFixTaskQuuids(CreateVulFixTaskQuuids [] CreateVulFixTaskQuuids) {
        this.CreateVulFixTaskQuuids = CreateVulFixTaskQuuids;
    }

    /**
     * Get <p>快照保存天数，  0 天表示不创建快照。24小时没有快照的主机必须要创建快照才能修复</p> 
     * @return SaveDays <p>快照保存天数，  0 天表示不创建快照。24小时没有快照的主机必须要创建快照才能修复</p>
     */
    public Long getSaveDays() {
        return this.SaveDays;
    }

    /**
     * Set <p>快照保存天数，  0 天表示不创建快照。24小时没有快照的主机必须要创建快照才能修复</p>
     * @param SaveDays <p>快照保存天数，  0 天表示不创建快照。24小时没有快照的主机必须要创建快照才能修复</p>
     */
    public void setSaveDays(Long SaveDays) {
        this.SaveDays = SaveDays;
    }

    /**
     * Get <p>快照名称</p> 
     * @return SnapshotName <p>快照名称</p>
     */
    public String getSnapshotName() {
        return this.SnapshotName;
    }

    /**
     * Set <p>快照名称</p>
     * @param SnapshotName <p>快照名称</p>
     */
    public void setSnapshotName(String SnapshotName) {
        this.SnapshotName = SnapshotName;
    }

    /**
     * Get <p>主机跳过快照并直接修复</p> 
     * @return SnapshotExceptionQuuids <p>主机跳过快照并直接修复</p>
     */
    public String [] getSnapshotExceptionQuuids() {
        return this.SnapshotExceptionQuuids;
    }

    /**
     * Set <p>主机跳过快照并直接修复</p>
     * @param SnapshotExceptionQuuids <p>主机跳过快照并直接修复</p>
     */
    public void setSnapshotExceptionQuuids(String [] SnapshotExceptionQuuids) {
        this.SnapshotExceptionQuuids = SnapshotExceptionQuuids;
    }

    public CreateVulFixRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateVulFixRequest(CreateVulFixRequest source) {
        if (source.CreateVulFixTaskQuuids != null) {
            this.CreateVulFixTaskQuuids = new CreateVulFixTaskQuuids[source.CreateVulFixTaskQuuids.length];
            for (int i = 0; i < source.CreateVulFixTaskQuuids.length; i++) {
                this.CreateVulFixTaskQuuids[i] = new CreateVulFixTaskQuuids(source.CreateVulFixTaskQuuids[i]);
            }
        }
        if (source.SaveDays != null) {
            this.SaveDays = new Long(source.SaveDays);
        }
        if (source.SnapshotName != null) {
            this.SnapshotName = new String(source.SnapshotName);
        }
        if (source.SnapshotExceptionQuuids != null) {
            this.SnapshotExceptionQuuids = new String[source.SnapshotExceptionQuuids.length];
            for (int i = 0; i < source.SnapshotExceptionQuuids.length; i++) {
                this.SnapshotExceptionQuuids[i] = new String(source.SnapshotExceptionQuuids[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "CreateVulFixTaskQuuids.", this.CreateVulFixTaskQuuids);
        this.setParamSimple(map, prefix + "SaveDays", this.SaveDays);
        this.setParamSimple(map, prefix + "SnapshotName", this.SnapshotName);
        this.setParamArraySimple(map, prefix + "SnapshotExceptionQuuids.", this.SnapshotExceptionQuuids);

    }
}

