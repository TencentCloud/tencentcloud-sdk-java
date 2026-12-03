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

    }
}

