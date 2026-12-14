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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SessionResult extends AbstractModel {

    /**
    * <p>用户名</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>姓名</p>
    */
    @SerializedName("RealName")
    @Expose
    private String RealName;

    /**
    * <p>主机账号</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
    * <p>开始时间</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>结束时间</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>会话大小</p><p>单位：Byte</p>
    */
    @SerializedName("Size")
    @Expose
    private Long Size;

    /**
    * <p>设备ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>设备名</p>
    */
    @SerializedName("DeviceName")
    @Expose
    private String DeviceName;

    /**
    * <p>内部Ip</p>
    */
    @SerializedName("PrivateIp")
    @Expose
    private String PrivateIp;

    /**
    * <p>外部Ip</p>
    */
    @SerializedName("PublicIp")
    @Expose
    private String PublicIp;

    /**
    * <p>来源Ip</p>
    */
    @SerializedName("FromIp")
    @Expose
    private String FromIp;

    /**
    * <p>会话持续时长</p><p>单位：秒</p>
    */
    @SerializedName("Duration")
    @Expose
    private Float Duration;

    /**
    * <p>该会话内命令数量 ，搜索图形会话时该字段无意义</p>
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>该会话内高危命令数，搜索图形时该字段无意义</p>
    */
    @SerializedName("DangerCount")
    @Expose
    private Long DangerCount;

    /**
    * <p>会话状态，如1会话活跃  2会话结束  3强制离线  4其他错误</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>会话Id</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>设备所属的地域</p>
    */
    @SerializedName("ApCode")
    @Expose
    private String ApCode;

    /**
    * <p>会话协议</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>应用资产类型：1-web</p>
    */
    @SerializedName("AppAssetKind")
    @Expose
    private Long AppAssetKind;

    /**
    * <p>应用资产url</p>
    */
    @SerializedName("AppAssetUrl")
    @Expose
    private String AppAssetUrl;

    /**
    * <p>回放类型 默认0, 1-rfb 2-mp4 3-ssh</p>
    */
    @SerializedName("ReplayType")
    @Expose
    private Long ReplayType;

    /**
    * <p>会话资产类型</p>
    */
    @SerializedName("DeviceKind")
    @Expose
    private String DeviceKind;

    /**
    * <p>K8S集群命名空间</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>K8S集群工作负载</p>
    */
    @SerializedName("Workload")
    @Expose
    private String Workload;

    /**
    * <p>K8S集群容器名称</p>
    */
    @SerializedName("PodName")
    @Expose
    private String PodName;

    /**
    * <p>访问方式 1-直链 2-客户端 3-web 大部分情况下是2</p>
    */
    @SerializedName("Mode")
    @Expose
    private Long Mode;

    /**
    * <p>是否禁用会话监控。0-不禁用；1-禁用会话，仅展示中断；2-禁用会话，不展示中断</p>
    */
    @SerializedName("DisableMonitor")
    @Expose
    private Long DisableMonitor;

    /**
    * <p>实时入带宽，单位Mbps</p>
    */
    @SerializedName("RealTimeBandwidthIn")
    @Expose
    private Float RealTimeBandwidthIn;

    /**
    * <p>实时出带宽，单位Mbps</p>
    */
    @SerializedName("RealTimeBandwidthOut")
    @Expose
    private Float RealTimeBandwidthOut;

    /**
     * Get <p>用户名</p> 
     * @return UserName <p>用户名</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>用户名</p>
     * @param UserName <p>用户名</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>姓名</p> 
     * @return RealName <p>姓名</p>
     */
    public String getRealName() {
        return this.RealName;
    }

    /**
     * Set <p>姓名</p>
     * @param RealName <p>姓名</p>
     */
    public void setRealName(String RealName) {
        this.RealName = RealName;
    }

    /**
     * Get <p>主机账号</p> 
     * @return Account <p>主机账号</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>主机账号</p>
     * @param Account <p>主机账号</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
    }

    /**
     * Get <p>开始时间</p> 
     * @return StartTime <p>开始时间</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间</p>
     * @param StartTime <p>开始时间</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间</p> 
     * @return EndTime <p>结束时间</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间</p>
     * @param EndTime <p>结束时间</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>会话大小</p><p>单位：Byte</p> 
     * @return Size <p>会话大小</p><p>单位：Byte</p>
     */
    public Long getSize() {
        return this.Size;
    }

    /**
     * Set <p>会话大小</p><p>单位：Byte</p>
     * @param Size <p>会话大小</p><p>单位：Byte</p>
     */
    public void setSize(Long Size) {
        this.Size = Size;
    }

    /**
     * Get <p>设备ID</p> 
     * @return InstanceId <p>设备ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>设备ID</p>
     * @param InstanceId <p>设备ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>设备名</p> 
     * @return DeviceName <p>设备名</p>
     */
    public String getDeviceName() {
        return this.DeviceName;
    }

    /**
     * Set <p>设备名</p>
     * @param DeviceName <p>设备名</p>
     */
    public void setDeviceName(String DeviceName) {
        this.DeviceName = DeviceName;
    }

    /**
     * Get <p>内部Ip</p> 
     * @return PrivateIp <p>内部Ip</p>
     */
    public String getPrivateIp() {
        return this.PrivateIp;
    }

    /**
     * Set <p>内部Ip</p>
     * @param PrivateIp <p>内部Ip</p>
     */
    public void setPrivateIp(String PrivateIp) {
        this.PrivateIp = PrivateIp;
    }

    /**
     * Get <p>外部Ip</p> 
     * @return PublicIp <p>外部Ip</p>
     */
    public String getPublicIp() {
        return this.PublicIp;
    }

    /**
     * Set <p>外部Ip</p>
     * @param PublicIp <p>外部Ip</p>
     */
    public void setPublicIp(String PublicIp) {
        this.PublicIp = PublicIp;
    }

    /**
     * Get <p>来源Ip</p> 
     * @return FromIp <p>来源Ip</p>
     */
    public String getFromIp() {
        return this.FromIp;
    }

    /**
     * Set <p>来源Ip</p>
     * @param FromIp <p>来源Ip</p>
     */
    public void setFromIp(String FromIp) {
        this.FromIp = FromIp;
    }

    /**
     * Get <p>会话持续时长</p><p>单位：秒</p> 
     * @return Duration <p>会话持续时长</p><p>单位：秒</p>
     */
    public Float getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>会话持续时长</p><p>单位：秒</p>
     * @param Duration <p>会话持续时长</p><p>单位：秒</p>
     */
    public void setDuration(Float Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>该会话内命令数量 ，搜索图形会话时该字段无意义</p> 
     * @return Count <p>该会话内命令数量 ，搜索图形会话时该字段无意义</p>
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>该会话内命令数量 ，搜索图形会话时该字段无意义</p>
     * @param Count <p>该会话内命令数量 ，搜索图形会话时该字段无意义</p>
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>该会话内高危命令数，搜索图形时该字段无意义</p> 
     * @return DangerCount <p>该会话内高危命令数，搜索图形时该字段无意义</p>
     */
    public Long getDangerCount() {
        return this.DangerCount;
    }

    /**
     * Set <p>该会话内高危命令数，搜索图形时该字段无意义</p>
     * @param DangerCount <p>该会话内高危命令数，搜索图形时该字段无意义</p>
     */
    public void setDangerCount(Long DangerCount) {
        this.DangerCount = DangerCount;
    }

    /**
     * Get <p>会话状态，如1会话活跃  2会话结束  3强制离线  4其他错误</p> 
     * @return Status <p>会话状态，如1会话活跃  2会话结束  3强制离线  4其他错误</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>会话状态，如1会话活跃  2会话结束  3强制离线  4其他错误</p>
     * @param Status <p>会话状态，如1会话活跃  2会话结束  3强制离线  4其他错误</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>会话Id</p> 
     * @return Id <p>会话Id</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>会话Id</p>
     * @param Id <p>会话Id</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>设备所属的地域</p> 
     * @return ApCode <p>设备所属的地域</p>
     */
    public String getApCode() {
        return this.ApCode;
    }

    /**
     * Set <p>设备所属的地域</p>
     * @param ApCode <p>设备所属的地域</p>
     */
    public void setApCode(String ApCode) {
        this.ApCode = ApCode;
    }

    /**
     * Get <p>会话协议</p> 
     * @return Protocol <p>会话协议</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>会话协议</p>
     * @param Protocol <p>会话协议</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>应用资产类型：1-web</p> 
     * @return AppAssetKind <p>应用资产类型：1-web</p>
     */
    public Long getAppAssetKind() {
        return this.AppAssetKind;
    }

    /**
     * Set <p>应用资产类型：1-web</p>
     * @param AppAssetKind <p>应用资产类型：1-web</p>
     */
    public void setAppAssetKind(Long AppAssetKind) {
        this.AppAssetKind = AppAssetKind;
    }

    /**
     * Get <p>应用资产url</p> 
     * @return AppAssetUrl <p>应用资产url</p>
     */
    public String getAppAssetUrl() {
        return this.AppAssetUrl;
    }

    /**
     * Set <p>应用资产url</p>
     * @param AppAssetUrl <p>应用资产url</p>
     */
    public void setAppAssetUrl(String AppAssetUrl) {
        this.AppAssetUrl = AppAssetUrl;
    }

    /**
     * Get <p>回放类型 默认0, 1-rfb 2-mp4 3-ssh</p> 
     * @return ReplayType <p>回放类型 默认0, 1-rfb 2-mp4 3-ssh</p>
     */
    public Long getReplayType() {
        return this.ReplayType;
    }

    /**
     * Set <p>回放类型 默认0, 1-rfb 2-mp4 3-ssh</p>
     * @param ReplayType <p>回放类型 默认0, 1-rfb 2-mp4 3-ssh</p>
     */
    public void setReplayType(Long ReplayType) {
        this.ReplayType = ReplayType;
    }

    /**
     * Get <p>会话资产类型</p> 
     * @return DeviceKind <p>会话资产类型</p>
     */
    public String getDeviceKind() {
        return this.DeviceKind;
    }

    /**
     * Set <p>会话资产类型</p>
     * @param DeviceKind <p>会话资产类型</p>
     */
    public void setDeviceKind(String DeviceKind) {
        this.DeviceKind = DeviceKind;
    }

    /**
     * Get <p>K8S集群命名空间</p> 
     * @return Namespace <p>K8S集群命名空间</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>K8S集群命名空间</p>
     * @param Namespace <p>K8S集群命名空间</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>K8S集群工作负载</p> 
     * @return Workload <p>K8S集群工作负载</p>
     */
    public String getWorkload() {
        return this.Workload;
    }

    /**
     * Set <p>K8S集群工作负载</p>
     * @param Workload <p>K8S集群工作负载</p>
     */
    public void setWorkload(String Workload) {
        this.Workload = Workload;
    }

    /**
     * Get <p>K8S集群容器名称</p> 
     * @return PodName <p>K8S集群容器名称</p>
     */
    public String getPodName() {
        return this.PodName;
    }

    /**
     * Set <p>K8S集群容器名称</p>
     * @param PodName <p>K8S集群容器名称</p>
     */
    public void setPodName(String PodName) {
        this.PodName = PodName;
    }

    /**
     * Get <p>访问方式 1-直链 2-客户端 3-web 大部分情况下是2</p> 
     * @return Mode <p>访问方式 1-直链 2-客户端 3-web 大部分情况下是2</p>
     */
    public Long getMode() {
        return this.Mode;
    }

    /**
     * Set <p>访问方式 1-直链 2-客户端 3-web 大部分情况下是2</p>
     * @param Mode <p>访问方式 1-直链 2-客户端 3-web 大部分情况下是2</p>
     */
    public void setMode(Long Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>是否禁用会话监控。0-不禁用；1-禁用会话，仅展示中断；2-禁用会话，不展示中断</p> 
     * @return DisableMonitor <p>是否禁用会话监控。0-不禁用；1-禁用会话，仅展示中断；2-禁用会话，不展示中断</p>
     */
    public Long getDisableMonitor() {
        return this.DisableMonitor;
    }

    /**
     * Set <p>是否禁用会话监控。0-不禁用；1-禁用会话，仅展示中断；2-禁用会话，不展示中断</p>
     * @param DisableMonitor <p>是否禁用会话监控。0-不禁用；1-禁用会话，仅展示中断；2-禁用会话，不展示中断</p>
     */
    public void setDisableMonitor(Long DisableMonitor) {
        this.DisableMonitor = DisableMonitor;
    }

    /**
     * Get <p>实时入带宽，单位Mbps</p> 
     * @return RealTimeBandwidthIn <p>实时入带宽，单位Mbps</p>
     */
    public Float getRealTimeBandwidthIn() {
        return this.RealTimeBandwidthIn;
    }

    /**
     * Set <p>实时入带宽，单位Mbps</p>
     * @param RealTimeBandwidthIn <p>实时入带宽，单位Mbps</p>
     */
    public void setRealTimeBandwidthIn(Float RealTimeBandwidthIn) {
        this.RealTimeBandwidthIn = RealTimeBandwidthIn;
    }

    /**
     * Get <p>实时出带宽，单位Mbps</p> 
     * @return RealTimeBandwidthOut <p>实时出带宽，单位Mbps</p>
     */
    public Float getRealTimeBandwidthOut() {
        return this.RealTimeBandwidthOut;
    }

    /**
     * Set <p>实时出带宽，单位Mbps</p>
     * @param RealTimeBandwidthOut <p>实时出带宽，单位Mbps</p>
     */
    public void setRealTimeBandwidthOut(Float RealTimeBandwidthOut) {
        this.RealTimeBandwidthOut = RealTimeBandwidthOut;
    }

    public SessionResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionResult(SessionResult source) {
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.RealName != null) {
            this.RealName = new String(source.RealName);
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Size != null) {
            this.Size = new Long(source.Size);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.DeviceName != null) {
            this.DeviceName = new String(source.DeviceName);
        }
        if (source.PrivateIp != null) {
            this.PrivateIp = new String(source.PrivateIp);
        }
        if (source.PublicIp != null) {
            this.PublicIp = new String(source.PublicIp);
        }
        if (source.FromIp != null) {
            this.FromIp = new String(source.FromIp);
        }
        if (source.Duration != null) {
            this.Duration = new Float(source.Duration);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.DangerCount != null) {
            this.DangerCount = new Long(source.DangerCount);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.ApCode != null) {
            this.ApCode = new String(source.ApCode);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.AppAssetKind != null) {
            this.AppAssetKind = new Long(source.AppAssetKind);
        }
        if (source.AppAssetUrl != null) {
            this.AppAssetUrl = new String(source.AppAssetUrl);
        }
        if (source.ReplayType != null) {
            this.ReplayType = new Long(source.ReplayType);
        }
        if (source.DeviceKind != null) {
            this.DeviceKind = new String(source.DeviceKind);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.Workload != null) {
            this.Workload = new String(source.Workload);
        }
        if (source.PodName != null) {
            this.PodName = new String(source.PodName);
        }
        if (source.Mode != null) {
            this.Mode = new Long(source.Mode);
        }
        if (source.DisableMonitor != null) {
            this.DisableMonitor = new Long(source.DisableMonitor);
        }
        if (source.RealTimeBandwidthIn != null) {
            this.RealTimeBandwidthIn = new Float(source.RealTimeBandwidthIn);
        }
        if (source.RealTimeBandwidthOut != null) {
            this.RealTimeBandwidthOut = new Float(source.RealTimeBandwidthOut);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "RealName", this.RealName);
        this.setParamSimple(map, prefix + "Account", this.Account);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Size", this.Size);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "DeviceName", this.DeviceName);
        this.setParamSimple(map, prefix + "PrivateIp", this.PrivateIp);
        this.setParamSimple(map, prefix + "PublicIp", this.PublicIp);
        this.setParamSimple(map, prefix + "FromIp", this.FromIp);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamSimple(map, prefix + "DangerCount", this.DangerCount);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "ApCode", this.ApCode);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "AppAssetKind", this.AppAssetKind);
        this.setParamSimple(map, prefix + "AppAssetUrl", this.AppAssetUrl);
        this.setParamSimple(map, prefix + "ReplayType", this.ReplayType);
        this.setParamSimple(map, prefix + "DeviceKind", this.DeviceKind);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "Workload", this.Workload);
        this.setParamSimple(map, prefix + "PodName", this.PodName);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "DisableMonitor", this.DisableMonitor);
        this.setParamSimple(map, prefix + "RealTimeBandwidthIn", this.RealTimeBandwidthIn);
        this.setParamSimple(map, prefix + "RealTimeBandwidthOut", this.RealTimeBandwidthOut);

    }
}

