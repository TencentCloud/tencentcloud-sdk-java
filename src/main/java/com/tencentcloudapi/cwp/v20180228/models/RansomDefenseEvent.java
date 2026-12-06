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

public class RansomDefenseEvent extends AbstractModel {

    /**
    * <p>事件id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>主机uuid</p>
    */
    @SerializedName("Uuid")
    @Expose
    private String Uuid;

    /**
    * <p>cvm uuid</p>
    */
    @SerializedName("Quuid")
    @Expose
    private String Quuid;

    /**
    * <p>主机名称</p>
    */
    @SerializedName("HostName")
    @Expose
    private String HostName;

    /**
    * <p>事件状态 0待处理，1已处理，2已信任，3处理中，4已恢复备份</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>被篡改文件路径</p>
    */
    @SerializedName("BaitFilePath")
    @Expose
    private String BaitFilePath;

    /**
    * <p>恶意文件路径</p>
    */
    @SerializedName("FilePath")
    @Expose
    private String FilePath;

    /**
    * <p>恶意进程id</p>
    */
    @SerializedName("Pid")
    @Expose
    private Long Pid;

    /**
    * <p>恶意进程参数</p>
    */
    @SerializedName("PidParam")
    @Expose
    private String PidParam;

    /**
    * <p>恶意文件大小</p>
    */
    @SerializedName("FileSize")
    @Expose
    private Long FileSize;

    /**
    * <p>恶意文件md5</p>
    */
    @SerializedName("FileMd5")
    @Expose
    private String FileMd5;

    /**
    * <p>事件类型：0加密勒索，1文件篡改</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>事件发送时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>cvm 实例id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>事件修改事件</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>策略id</p>
    */
    @SerializedName("StrategyId")
    @Expose
    private Long StrategyId;

    /**
    * <p>策略名称</p>
    */
    @SerializedName("StrategyName")
    @Expose
    private String StrategyName;

    /**
    * <p>主机外网ip</p>
    */
    @SerializedName("HostIp")
    @Expose
    private String HostIp;

    /**
    * <p>主机内网ip</p>
    */
    @SerializedName("WanIp")
    @Expose
    private String WanIp;

    /**
    * <p>进程树 base64 json</p>
    */
    @SerializedName("PsTree")
    @Expose
    private String PsTree;

    /**
    * <p>进程启动时间</p>
    */
    @SerializedName("ProcessStartTime")
    @Expose
    private String ProcessStartTime;

    /**
    * <p>主机拥有快照备份数</p>
    */
    @SerializedName("SnapshotNum")
    @Expose
    private Long SnapshotNum;

    /**
     * Get <p>事件id</p> 
     * @return Id <p>事件id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>事件id</p>
     * @param Id <p>事件id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>主机uuid</p> 
     * @return Uuid <p>主机uuid</p>
     */
    public String getUuid() {
        return this.Uuid;
    }

    /**
     * Set <p>主机uuid</p>
     * @param Uuid <p>主机uuid</p>
     */
    public void setUuid(String Uuid) {
        this.Uuid = Uuid;
    }

    /**
     * Get <p>cvm uuid</p> 
     * @return Quuid <p>cvm uuid</p>
     */
    public String getQuuid() {
        return this.Quuid;
    }

    /**
     * Set <p>cvm uuid</p>
     * @param Quuid <p>cvm uuid</p>
     */
    public void setQuuid(String Quuid) {
        this.Quuid = Quuid;
    }

    /**
     * Get <p>主机名称</p> 
     * @return HostName <p>主机名称</p>
     */
    public String getHostName() {
        return this.HostName;
    }

    /**
     * Set <p>主机名称</p>
     * @param HostName <p>主机名称</p>
     */
    public void setHostName(String HostName) {
        this.HostName = HostName;
    }

    /**
     * Get <p>事件状态 0待处理，1已处理，2已信任，3处理中，4已恢复备份</p> 
     * @return Status <p>事件状态 0待处理，1已处理，2已信任，3处理中，4已恢复备份</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>事件状态 0待处理，1已处理，2已信任，3处理中，4已恢复备份</p>
     * @param Status <p>事件状态 0待处理，1已处理，2已信任，3处理中，4已恢复备份</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>被篡改文件路径</p> 
     * @return BaitFilePath <p>被篡改文件路径</p>
     */
    public String getBaitFilePath() {
        return this.BaitFilePath;
    }

    /**
     * Set <p>被篡改文件路径</p>
     * @param BaitFilePath <p>被篡改文件路径</p>
     */
    public void setBaitFilePath(String BaitFilePath) {
        this.BaitFilePath = BaitFilePath;
    }

    /**
     * Get <p>恶意文件路径</p> 
     * @return FilePath <p>恶意文件路径</p>
     */
    public String getFilePath() {
        return this.FilePath;
    }

    /**
     * Set <p>恶意文件路径</p>
     * @param FilePath <p>恶意文件路径</p>
     */
    public void setFilePath(String FilePath) {
        this.FilePath = FilePath;
    }

    /**
     * Get <p>恶意进程id</p> 
     * @return Pid <p>恶意进程id</p>
     */
    public Long getPid() {
        return this.Pid;
    }

    /**
     * Set <p>恶意进程id</p>
     * @param Pid <p>恶意进程id</p>
     */
    public void setPid(Long Pid) {
        this.Pid = Pid;
    }

    /**
     * Get <p>恶意进程参数</p> 
     * @return PidParam <p>恶意进程参数</p>
     */
    public String getPidParam() {
        return this.PidParam;
    }

    /**
     * Set <p>恶意进程参数</p>
     * @param PidParam <p>恶意进程参数</p>
     */
    public void setPidParam(String PidParam) {
        this.PidParam = PidParam;
    }

    /**
     * Get <p>恶意文件大小</p> 
     * @return FileSize <p>恶意文件大小</p>
     */
    public Long getFileSize() {
        return this.FileSize;
    }

    /**
     * Set <p>恶意文件大小</p>
     * @param FileSize <p>恶意文件大小</p>
     */
    public void setFileSize(Long FileSize) {
        this.FileSize = FileSize;
    }

    /**
     * Get <p>恶意文件md5</p> 
     * @return FileMd5 <p>恶意文件md5</p>
     */
    public String getFileMd5() {
        return this.FileMd5;
    }

    /**
     * Set <p>恶意文件md5</p>
     * @param FileMd5 <p>恶意文件md5</p>
     */
    public void setFileMd5(String FileMd5) {
        this.FileMd5 = FileMd5;
    }

    /**
     * Get <p>事件类型：0加密勒索，1文件篡改</p> 
     * @return Type <p>事件类型：0加密勒索，1文件篡改</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>事件类型：0加密勒索，1文件篡改</p>
     * @param Type <p>事件类型：0加密勒索，1文件篡改</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>事件发送时间</p> 
     * @return CreateTime <p>事件发送时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>事件发送时间</p>
     * @param CreateTime <p>事件发送时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>cvm 实例id</p> 
     * @return InstanceId <p>cvm 实例id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>cvm 实例id</p>
     * @param InstanceId <p>cvm 实例id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>事件修改事件</p> 
     * @return ModifyTime <p>事件修改事件</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>事件修改事件</p>
     * @param ModifyTime <p>事件修改事件</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>策略id</p> 
     * @return StrategyId <p>策略id</p>
     */
    public Long getStrategyId() {
        return this.StrategyId;
    }

    /**
     * Set <p>策略id</p>
     * @param StrategyId <p>策略id</p>
     */
    public void setStrategyId(Long StrategyId) {
        this.StrategyId = StrategyId;
    }

    /**
     * Get <p>策略名称</p> 
     * @return StrategyName <p>策略名称</p>
     */
    public String getStrategyName() {
        return this.StrategyName;
    }

    /**
     * Set <p>策略名称</p>
     * @param StrategyName <p>策略名称</p>
     */
    public void setStrategyName(String StrategyName) {
        this.StrategyName = StrategyName;
    }

    /**
     * Get <p>主机外网ip</p> 
     * @return HostIp <p>主机外网ip</p>
     */
    public String getHostIp() {
        return this.HostIp;
    }

    /**
     * Set <p>主机外网ip</p>
     * @param HostIp <p>主机外网ip</p>
     */
    public void setHostIp(String HostIp) {
        this.HostIp = HostIp;
    }

    /**
     * Get <p>主机内网ip</p> 
     * @return WanIp <p>主机内网ip</p>
     */
    public String getWanIp() {
        return this.WanIp;
    }

    /**
     * Set <p>主机内网ip</p>
     * @param WanIp <p>主机内网ip</p>
     */
    public void setWanIp(String WanIp) {
        this.WanIp = WanIp;
    }

    /**
     * Get <p>进程树 base64 json</p> 
     * @return PsTree <p>进程树 base64 json</p>
     */
    public String getPsTree() {
        return this.PsTree;
    }

    /**
     * Set <p>进程树 base64 json</p>
     * @param PsTree <p>进程树 base64 json</p>
     */
    public void setPsTree(String PsTree) {
        this.PsTree = PsTree;
    }

    /**
     * Get <p>进程启动时间</p> 
     * @return ProcessStartTime <p>进程启动时间</p>
     */
    public String getProcessStartTime() {
        return this.ProcessStartTime;
    }

    /**
     * Set <p>进程启动时间</p>
     * @param ProcessStartTime <p>进程启动时间</p>
     */
    public void setProcessStartTime(String ProcessStartTime) {
        this.ProcessStartTime = ProcessStartTime;
    }

    /**
     * Get <p>主机拥有快照备份数</p> 
     * @return SnapshotNum <p>主机拥有快照备份数</p>
     */
    public Long getSnapshotNum() {
        return this.SnapshotNum;
    }

    /**
     * Set <p>主机拥有快照备份数</p>
     * @param SnapshotNum <p>主机拥有快照备份数</p>
     */
    public void setSnapshotNum(Long SnapshotNum) {
        this.SnapshotNum = SnapshotNum;
    }

    public RansomDefenseEvent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RansomDefenseEvent(RansomDefenseEvent source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Uuid != null) {
            this.Uuid = new String(source.Uuid);
        }
        if (source.Quuid != null) {
            this.Quuid = new String(source.Quuid);
        }
        if (source.HostName != null) {
            this.HostName = new String(source.HostName);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.BaitFilePath != null) {
            this.BaitFilePath = new String(source.BaitFilePath);
        }
        if (source.FilePath != null) {
            this.FilePath = new String(source.FilePath);
        }
        if (source.Pid != null) {
            this.Pid = new Long(source.Pid);
        }
        if (source.PidParam != null) {
            this.PidParam = new String(source.PidParam);
        }
        if (source.FileSize != null) {
            this.FileSize = new Long(source.FileSize);
        }
        if (source.FileMd5 != null) {
            this.FileMd5 = new String(source.FileMd5);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.StrategyId != null) {
            this.StrategyId = new Long(source.StrategyId);
        }
        if (source.StrategyName != null) {
            this.StrategyName = new String(source.StrategyName);
        }
        if (source.HostIp != null) {
            this.HostIp = new String(source.HostIp);
        }
        if (source.WanIp != null) {
            this.WanIp = new String(source.WanIp);
        }
        if (source.PsTree != null) {
            this.PsTree = new String(source.PsTree);
        }
        if (source.ProcessStartTime != null) {
            this.ProcessStartTime = new String(source.ProcessStartTime);
        }
        if (source.SnapshotNum != null) {
            this.SnapshotNum = new Long(source.SnapshotNum);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Uuid", this.Uuid);
        this.setParamSimple(map, prefix + "Quuid", this.Quuid);
        this.setParamSimple(map, prefix + "HostName", this.HostName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "BaitFilePath", this.BaitFilePath);
        this.setParamSimple(map, prefix + "FilePath", this.FilePath);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "PidParam", this.PidParam);
        this.setParamSimple(map, prefix + "FileSize", this.FileSize);
        this.setParamSimple(map, prefix + "FileMd5", this.FileMd5);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "StrategyId", this.StrategyId);
        this.setParamSimple(map, prefix + "StrategyName", this.StrategyName);
        this.setParamSimple(map, prefix + "HostIp", this.HostIp);
        this.setParamSimple(map, prefix + "WanIp", this.WanIp);
        this.setParamSimple(map, prefix + "PsTree", this.PsTree);
        this.setParamSimple(map, prefix + "ProcessStartTime", this.ProcessStartTime);
        this.setParamSimple(map, prefix + "SnapshotNum", this.SnapshotNum);

    }
}

