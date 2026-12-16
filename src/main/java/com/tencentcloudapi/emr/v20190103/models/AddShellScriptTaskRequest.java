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

public class AddShellScriptTaskRequest extends AbstractModel {

    /**
    * <p>集群实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>执行脚本的节点UUID列表</p>
    */
    @SerializedName("HostUUIDList")
    @Expose
    private String [] HostUUIDList;

    /**
    * <p>任务名</p>
    */
    @SerializedName("CustomTaskName")
    @Expose
    private String CustomTaskName;

    /**
    * <p>脚本描述信息</p>
    */
    @SerializedName("ShellFileList")
    @Expose
    private PreExecuteFileSettings [] ShellFileList;

    /**
    * <p>单节点的任务超时时间</p>
    */
    @SerializedName("TimeOut")
    @Expose
    private Long TimeOut;

    /**
    * <p>周期任务设置</p>
    */
    @SerializedName("Cycle")
    @Expose
    private Cycle Cycle;

    /**
    * <p>周期开始时间</p>
    */
    @SerializedName("StartDate")
    @Expose
    private String StartDate;

    /**
    * <p>周期结束时间</p>
    */
    @SerializedName("EndDate")
    @Expose
    private String EndDate;

    /**
    * <p>周期任务/单次任务</p><p>枚举值：</p><ul><li>0： 单次任务</li><li>1： 周期任务</li></ul>
    */
    @SerializedName("ExecuteType")
    @Expose
    private Long ExecuteType;

    /**
     * Get <p>集群实例ID</p> 
     * @return InstanceId <p>集群实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>集群实例ID</p>
     * @param InstanceId <p>集群实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>执行脚本的节点UUID列表</p> 
     * @return HostUUIDList <p>执行脚本的节点UUID列表</p>
     */
    public String [] getHostUUIDList() {
        return this.HostUUIDList;
    }

    /**
     * Set <p>执行脚本的节点UUID列表</p>
     * @param HostUUIDList <p>执行脚本的节点UUID列表</p>
     */
    public void setHostUUIDList(String [] HostUUIDList) {
        this.HostUUIDList = HostUUIDList;
    }

    /**
     * Get <p>任务名</p> 
     * @return CustomTaskName <p>任务名</p>
     */
    public String getCustomTaskName() {
        return this.CustomTaskName;
    }

    /**
     * Set <p>任务名</p>
     * @param CustomTaskName <p>任务名</p>
     */
    public void setCustomTaskName(String CustomTaskName) {
        this.CustomTaskName = CustomTaskName;
    }

    /**
     * Get <p>脚本描述信息</p> 
     * @return ShellFileList <p>脚本描述信息</p>
     */
    public PreExecuteFileSettings [] getShellFileList() {
        return this.ShellFileList;
    }

    /**
     * Set <p>脚本描述信息</p>
     * @param ShellFileList <p>脚本描述信息</p>
     */
    public void setShellFileList(PreExecuteFileSettings [] ShellFileList) {
        this.ShellFileList = ShellFileList;
    }

    /**
     * Get <p>单节点的任务超时时间</p> 
     * @return TimeOut <p>单节点的任务超时时间</p>
     */
    public Long getTimeOut() {
        return this.TimeOut;
    }

    /**
     * Set <p>单节点的任务超时时间</p>
     * @param TimeOut <p>单节点的任务超时时间</p>
     */
    public void setTimeOut(Long TimeOut) {
        this.TimeOut = TimeOut;
    }

    /**
     * Get <p>周期任务设置</p> 
     * @return Cycle <p>周期任务设置</p>
     */
    public Cycle getCycle() {
        return this.Cycle;
    }

    /**
     * Set <p>周期任务设置</p>
     * @param Cycle <p>周期任务设置</p>
     */
    public void setCycle(Cycle Cycle) {
        this.Cycle = Cycle;
    }

    /**
     * Get <p>周期开始时间</p> 
     * @return StartDate <p>周期开始时间</p>
     */
    public String getStartDate() {
        return this.StartDate;
    }

    /**
     * Set <p>周期开始时间</p>
     * @param StartDate <p>周期开始时间</p>
     */
    public void setStartDate(String StartDate) {
        this.StartDate = StartDate;
    }

    /**
     * Get <p>周期结束时间</p> 
     * @return EndDate <p>周期结束时间</p>
     */
    public String getEndDate() {
        return this.EndDate;
    }

    /**
     * Set <p>周期结束时间</p>
     * @param EndDate <p>周期结束时间</p>
     */
    public void setEndDate(String EndDate) {
        this.EndDate = EndDate;
    }

    /**
     * Get <p>周期任务/单次任务</p><p>枚举值：</p><ul><li>0： 单次任务</li><li>1： 周期任务</li></ul> 
     * @return ExecuteType <p>周期任务/单次任务</p><p>枚举值：</p><ul><li>0： 单次任务</li><li>1： 周期任务</li></ul>
     */
    public Long getExecuteType() {
        return this.ExecuteType;
    }

    /**
     * Set <p>周期任务/单次任务</p><p>枚举值：</p><ul><li>0： 单次任务</li><li>1： 周期任务</li></ul>
     * @param ExecuteType <p>周期任务/单次任务</p><p>枚举值：</p><ul><li>0： 单次任务</li><li>1： 周期任务</li></ul>
     */
    public void setExecuteType(Long ExecuteType) {
        this.ExecuteType = ExecuteType;
    }

    public AddShellScriptTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddShellScriptTaskRequest(AddShellScriptTaskRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.HostUUIDList != null) {
            this.HostUUIDList = new String[source.HostUUIDList.length];
            for (int i = 0; i < source.HostUUIDList.length; i++) {
                this.HostUUIDList[i] = new String(source.HostUUIDList[i]);
            }
        }
        if (source.CustomTaskName != null) {
            this.CustomTaskName = new String(source.CustomTaskName);
        }
        if (source.ShellFileList != null) {
            this.ShellFileList = new PreExecuteFileSettings[source.ShellFileList.length];
            for (int i = 0; i < source.ShellFileList.length; i++) {
                this.ShellFileList[i] = new PreExecuteFileSettings(source.ShellFileList[i]);
            }
        }
        if (source.TimeOut != null) {
            this.TimeOut = new Long(source.TimeOut);
        }
        if (source.Cycle != null) {
            this.Cycle = new Cycle(source.Cycle);
        }
        if (source.StartDate != null) {
            this.StartDate = new String(source.StartDate);
        }
        if (source.EndDate != null) {
            this.EndDate = new String(source.EndDate);
        }
        if (source.ExecuteType != null) {
            this.ExecuteType = new Long(source.ExecuteType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArraySimple(map, prefix + "HostUUIDList.", this.HostUUIDList);
        this.setParamSimple(map, prefix + "CustomTaskName", this.CustomTaskName);
        this.setParamArrayObj(map, prefix + "ShellFileList.", this.ShellFileList);
        this.setParamSimple(map, prefix + "TimeOut", this.TimeOut);
        this.setParamObj(map, prefix + "Cycle.", this.Cycle);
        this.setParamSimple(map, prefix + "StartDate", this.StartDate);
        this.setParamSimple(map, prefix + "EndDate", this.EndDate);
        this.setParamSimple(map, prefix + "ExecuteType", this.ExecuteType);

    }
}

