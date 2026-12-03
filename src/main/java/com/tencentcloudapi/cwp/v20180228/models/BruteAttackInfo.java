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

public class BruteAttackInfo extends AbstractModel {

    /**
    * <p>唯一Id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>主机安全客户端唯一标识UUID</p>
    */
    @SerializedName("Uuid")
    @Expose
    private String Uuid;

    /**
    * <p>主机ip</p>
    */
    @SerializedName("MachineIp")
    @Expose
    private String MachineIp;

    /**
    * <p>主机名</p>
    */
    @SerializedName("MachineName")
    @Expose
    private String MachineName;

    /**
    * <p>用户名</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>来源ip</p>
    */
    @SerializedName("SrcIp")
    @Expose
    private String SrcIp;

    /**
    * <p>SUCCESS：破解成功；FAILED：破解失败</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>国家id</p>
    */
    @SerializedName("Country")
    @Expose
    private Long Country;

    /**
    * <p>城市id</p>
    */
    @SerializedName("City")
    @Expose
    private Long City;

    /**
    * <p>省份id</p>
    */
    @SerializedName("Province")
    @Expose
    private Long Province;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>0 -未阻断(客户端版本过低或阻断尝试下发中（10秒内会更新阻断状态）。)<br>1 -阻断(本次已完成。)<br>2 -阻断失败(服务暂不可用，本次未成功阻断。)<br>3 -不阻断(来源 IP 为内网 IP，为降低误拦本次未阻断。)<br>4 -不阻断(可用区不支持阻断)<br>10-阻断中<br>81-不阻断(未开启自动阻断。)<br>82-不阻断(主机防护版本不支持阻断。)<br>83-不阻断(来源 IP 命中用户白名单。)<br>86-不阻断(来源 IP 命中智能过白（威胁情报白名单），为降低误拦本次未阻断。)<br>87-不阻断(客户端离线，无法下发阻断。)<br>88-不阻断(来源 IP 命中智能过白（归属于本账号下的公网IP），为降低误拦本次未阻断。)<br>89-不阻断(来源 IP 为 IPv6，暂不支持阻断。)<br>90-不阻断(来源 IP 命中智能过白（影响客户广度较低），为降低误拦本次未阻断。)</p>
    */
    @SerializedName("BanStatus")
    @Expose
    private Long BanStatus;

    /**
    * <p>事件类型：200-暴力破解事件，300-暴力破解成功事件（页面展示），400-暴力破解不存在的账号事件</p>
    */
    @SerializedName("EventType")
    @Expose
    private Long EventType;

    /**
    * <p>发生次数</p>
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>机器UUID</p>
    */
    @SerializedName("Quuid")
    @Expose
    private String Quuid;

    /**
    * <p>是否为专业版（true/false）</p>
    */
    @SerializedName("IsProVersion")
    @Expose
    private Boolean IsProVersion;

    /**
    * <p>被攻击的服务的用户名</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>端口</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>最近攻击时间</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>0：待处理，1：忽略，5：已处理，6：加入白名单</p>
    */
    @SerializedName("DataStatus")
    @Expose
    private Long DataStatus;

    /**
    * <p>附加信息</p>
    */
    @SerializedName("MachineExtraInfo")
    @Expose
    private MachineExtraInfo MachineExtraInfo;

    /**
    * <p>地理位置中文名</p>
    */
    @SerializedName("Location")
    @Expose
    private String Location;

    /**
    * <p>威胁等级：0低危，1中危，2高危</p>
    */
    @SerializedName("RiskLevel")
    @Expose
    private Long RiskLevel;

    /**
    * <p>事件来源：0--阻断规则，1--威胁情报</p>
    */
    @SerializedName("DataFrom")
    @Expose
    private Long DataFrom;

    /**
    * <p>破解状态说明</p>
    */
    @SerializedName("AttackStatusDesc")
    @Expose
    private String AttackStatusDesc;

    /**
    * <p>阻断过期时间（仅阻断中事件有效）</p>
    */
    @SerializedName("BanExpiredTime")
    @Expose
    private String BanExpiredTime;

    /**
    * <p>IP分析</p>
    */
    @SerializedName("IPAnalyse")
    @Expose
    private IPAnalyse IPAnalyse;

    /**
    * <p>机器类型</p>
    */
    @SerializedName("MachineType")
    @Expose
    private String MachineType;

    /**
     * Get <p>唯一Id</p> 
     * @return Id <p>唯一Id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>唯一Id</p>
     * @param Id <p>唯一Id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>主机安全客户端唯一标识UUID</p> 
     * @return Uuid <p>主机安全客户端唯一标识UUID</p>
     */
    public String getUuid() {
        return this.Uuid;
    }

    /**
     * Set <p>主机安全客户端唯一标识UUID</p>
     * @param Uuid <p>主机安全客户端唯一标识UUID</p>
     */
    public void setUuid(String Uuid) {
        this.Uuid = Uuid;
    }

    /**
     * Get <p>主机ip</p> 
     * @return MachineIp <p>主机ip</p>
     */
    public String getMachineIp() {
        return this.MachineIp;
    }

    /**
     * Set <p>主机ip</p>
     * @param MachineIp <p>主机ip</p>
     */
    public void setMachineIp(String MachineIp) {
        this.MachineIp = MachineIp;
    }

    /**
     * Get <p>主机名</p> 
     * @return MachineName <p>主机名</p>
     */
    public String getMachineName() {
        return this.MachineName;
    }

    /**
     * Set <p>主机名</p>
     * @param MachineName <p>主机名</p>
     */
    public void setMachineName(String MachineName) {
        this.MachineName = MachineName;
    }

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
     * Get <p>来源ip</p> 
     * @return SrcIp <p>来源ip</p>
     */
    public String getSrcIp() {
        return this.SrcIp;
    }

    /**
     * Set <p>来源ip</p>
     * @param SrcIp <p>来源ip</p>
     */
    public void setSrcIp(String SrcIp) {
        this.SrcIp = SrcIp;
    }

    /**
     * Get <p>SUCCESS：破解成功；FAILED：破解失败</p> 
     * @return Status <p>SUCCESS：破解成功；FAILED：破解失败</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>SUCCESS：破解成功；FAILED：破解失败</p>
     * @param Status <p>SUCCESS：破解成功；FAILED：破解失败</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>国家id</p> 
     * @return Country <p>国家id</p>
     */
    public Long getCountry() {
        return this.Country;
    }

    /**
     * Set <p>国家id</p>
     * @param Country <p>国家id</p>
     */
    public void setCountry(Long Country) {
        this.Country = Country;
    }

    /**
     * Get <p>城市id</p> 
     * @return City <p>城市id</p>
     */
    public Long getCity() {
        return this.City;
    }

    /**
     * Set <p>城市id</p>
     * @param City <p>城市id</p>
     */
    public void setCity(Long City) {
        this.City = City;
    }

    /**
     * Get <p>省份id</p> 
     * @return Province <p>省份id</p>
     */
    public Long getProvince() {
        return this.Province;
    }

    /**
     * Set <p>省份id</p>
     * @param Province <p>省份id</p>
     */
    public void setProvince(Long Province) {
        this.Province = Province;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>0 -未阻断(客户端版本过低或阻断尝试下发中（10秒内会更新阻断状态）。)<br>1 -阻断(本次已完成。)<br>2 -阻断失败(服务暂不可用，本次未成功阻断。)<br>3 -不阻断(来源 IP 为内网 IP，为降低误拦本次未阻断。)<br>4 -不阻断(可用区不支持阻断)<br>10-阻断中<br>81-不阻断(未开启自动阻断。)<br>82-不阻断(主机防护版本不支持阻断。)<br>83-不阻断(来源 IP 命中用户白名单。)<br>86-不阻断(来源 IP 命中智能过白（威胁情报白名单），为降低误拦本次未阻断。)<br>87-不阻断(客户端离线，无法下发阻断。)<br>88-不阻断(来源 IP 命中智能过白（归属于本账号下的公网IP），为降低误拦本次未阻断。)<br>89-不阻断(来源 IP 为 IPv6，暂不支持阻断。)<br>90-不阻断(来源 IP 命中智能过白（影响客户广度较低），为降低误拦本次未阻断。)</p> 
     * @return BanStatus <p>0 -未阻断(客户端版本过低或阻断尝试下发中（10秒内会更新阻断状态）。)<br>1 -阻断(本次已完成。)<br>2 -阻断失败(服务暂不可用，本次未成功阻断。)<br>3 -不阻断(来源 IP 为内网 IP，为降低误拦本次未阻断。)<br>4 -不阻断(可用区不支持阻断)<br>10-阻断中<br>81-不阻断(未开启自动阻断。)<br>82-不阻断(主机防护版本不支持阻断。)<br>83-不阻断(来源 IP 命中用户白名单。)<br>86-不阻断(来源 IP 命中智能过白（威胁情报白名单），为降低误拦本次未阻断。)<br>87-不阻断(客户端离线，无法下发阻断。)<br>88-不阻断(来源 IP 命中智能过白（归属于本账号下的公网IP），为降低误拦本次未阻断。)<br>89-不阻断(来源 IP 为 IPv6，暂不支持阻断。)<br>90-不阻断(来源 IP 命中智能过白（影响客户广度较低），为降低误拦本次未阻断。)</p>
     */
    public Long getBanStatus() {
        return this.BanStatus;
    }

    /**
     * Set <p>0 -未阻断(客户端版本过低或阻断尝试下发中（10秒内会更新阻断状态）。)<br>1 -阻断(本次已完成。)<br>2 -阻断失败(服务暂不可用，本次未成功阻断。)<br>3 -不阻断(来源 IP 为内网 IP，为降低误拦本次未阻断。)<br>4 -不阻断(可用区不支持阻断)<br>10-阻断中<br>81-不阻断(未开启自动阻断。)<br>82-不阻断(主机防护版本不支持阻断。)<br>83-不阻断(来源 IP 命中用户白名单。)<br>86-不阻断(来源 IP 命中智能过白（威胁情报白名单），为降低误拦本次未阻断。)<br>87-不阻断(客户端离线，无法下发阻断。)<br>88-不阻断(来源 IP 命中智能过白（归属于本账号下的公网IP），为降低误拦本次未阻断。)<br>89-不阻断(来源 IP 为 IPv6，暂不支持阻断。)<br>90-不阻断(来源 IP 命中智能过白（影响客户广度较低），为降低误拦本次未阻断。)</p>
     * @param BanStatus <p>0 -未阻断(客户端版本过低或阻断尝试下发中（10秒内会更新阻断状态）。)<br>1 -阻断(本次已完成。)<br>2 -阻断失败(服务暂不可用，本次未成功阻断。)<br>3 -不阻断(来源 IP 为内网 IP，为降低误拦本次未阻断。)<br>4 -不阻断(可用区不支持阻断)<br>10-阻断中<br>81-不阻断(未开启自动阻断。)<br>82-不阻断(主机防护版本不支持阻断。)<br>83-不阻断(来源 IP 命中用户白名单。)<br>86-不阻断(来源 IP 命中智能过白（威胁情报白名单），为降低误拦本次未阻断。)<br>87-不阻断(客户端离线，无法下发阻断。)<br>88-不阻断(来源 IP 命中智能过白（归属于本账号下的公网IP），为降低误拦本次未阻断。)<br>89-不阻断(来源 IP 为 IPv6，暂不支持阻断。)<br>90-不阻断(来源 IP 命中智能过白（影响客户广度较低），为降低误拦本次未阻断。)</p>
     */
    public void setBanStatus(Long BanStatus) {
        this.BanStatus = BanStatus;
    }

    /**
     * Get <p>事件类型：200-暴力破解事件，300-暴力破解成功事件（页面展示），400-暴力破解不存在的账号事件</p> 
     * @return EventType <p>事件类型：200-暴力破解事件，300-暴力破解成功事件（页面展示），400-暴力破解不存在的账号事件</p>
     */
    public Long getEventType() {
        return this.EventType;
    }

    /**
     * Set <p>事件类型：200-暴力破解事件，300-暴力破解成功事件（页面展示），400-暴力破解不存在的账号事件</p>
     * @param EventType <p>事件类型：200-暴力破解事件，300-暴力破解成功事件（页面展示），400-暴力破解不存在的账号事件</p>
     */
    public void setEventType(Long EventType) {
        this.EventType = EventType;
    }

    /**
     * Get <p>发生次数</p> 
     * @return Count <p>发生次数</p>
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>发生次数</p>
     * @param Count <p>发生次数</p>
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>机器UUID</p> 
     * @return Quuid <p>机器UUID</p>
     */
    public String getQuuid() {
        return this.Quuid;
    }

    /**
     * Set <p>机器UUID</p>
     * @param Quuid <p>机器UUID</p>
     */
    public void setQuuid(String Quuid) {
        this.Quuid = Quuid;
    }

    /**
     * Get <p>是否为专业版（true/false）</p> 
     * @return IsProVersion <p>是否为专业版（true/false）</p>
     */
    public Boolean getIsProVersion() {
        return this.IsProVersion;
    }

    /**
     * Set <p>是否为专业版（true/false）</p>
     * @param IsProVersion <p>是否为专业版（true/false）</p>
     */
    public void setIsProVersion(Boolean IsProVersion) {
        this.IsProVersion = IsProVersion;
    }

    /**
     * Get <p>被攻击的服务的用户名</p> 
     * @return Protocol <p>被攻击的服务的用户名</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>被攻击的服务的用户名</p>
     * @param Protocol <p>被攻击的服务的用户名</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>端口</p> 
     * @return Port <p>端口</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>端口</p>
     * @param Port <p>端口</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>最近攻击时间</p> 
     * @return ModifyTime <p>最近攻击时间</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>最近攻击时间</p>
     * @param ModifyTime <p>最近攻击时间</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>0：待处理，1：忽略，5：已处理，6：加入白名单</p> 
     * @return DataStatus <p>0：待处理，1：忽略，5：已处理，6：加入白名单</p>
     */
    public Long getDataStatus() {
        return this.DataStatus;
    }

    /**
     * Set <p>0：待处理，1：忽略，5：已处理，6：加入白名单</p>
     * @param DataStatus <p>0：待处理，1：忽略，5：已处理，6：加入白名单</p>
     */
    public void setDataStatus(Long DataStatus) {
        this.DataStatus = DataStatus;
    }

    /**
     * Get <p>附加信息</p> 
     * @return MachineExtraInfo <p>附加信息</p>
     */
    public MachineExtraInfo getMachineExtraInfo() {
        return this.MachineExtraInfo;
    }

    /**
     * Set <p>附加信息</p>
     * @param MachineExtraInfo <p>附加信息</p>
     */
    public void setMachineExtraInfo(MachineExtraInfo MachineExtraInfo) {
        this.MachineExtraInfo = MachineExtraInfo;
    }

    /**
     * Get <p>地理位置中文名</p> 
     * @return Location <p>地理位置中文名</p>
     */
    public String getLocation() {
        return this.Location;
    }

    /**
     * Set <p>地理位置中文名</p>
     * @param Location <p>地理位置中文名</p>
     */
    public void setLocation(String Location) {
        this.Location = Location;
    }

    /**
     * Get <p>威胁等级：0低危，1中危，2高危</p> 
     * @return RiskLevel <p>威胁等级：0低危，1中危，2高危</p>
     */
    public Long getRiskLevel() {
        return this.RiskLevel;
    }

    /**
     * Set <p>威胁等级：0低危，1中危，2高危</p>
     * @param RiskLevel <p>威胁等级：0低危，1中危，2高危</p>
     */
    public void setRiskLevel(Long RiskLevel) {
        this.RiskLevel = RiskLevel;
    }

    /**
     * Get <p>事件来源：0--阻断规则，1--威胁情报</p> 
     * @return DataFrom <p>事件来源：0--阻断规则，1--威胁情报</p>
     */
    public Long getDataFrom() {
        return this.DataFrom;
    }

    /**
     * Set <p>事件来源：0--阻断规则，1--威胁情报</p>
     * @param DataFrom <p>事件来源：0--阻断规则，1--威胁情报</p>
     */
    public void setDataFrom(Long DataFrom) {
        this.DataFrom = DataFrom;
    }

    /**
     * Get <p>破解状态说明</p> 
     * @return AttackStatusDesc <p>破解状态说明</p>
     */
    public String getAttackStatusDesc() {
        return this.AttackStatusDesc;
    }

    /**
     * Set <p>破解状态说明</p>
     * @param AttackStatusDesc <p>破解状态说明</p>
     */
    public void setAttackStatusDesc(String AttackStatusDesc) {
        this.AttackStatusDesc = AttackStatusDesc;
    }

    /**
     * Get <p>阻断过期时间（仅阻断中事件有效）</p> 
     * @return BanExpiredTime <p>阻断过期时间（仅阻断中事件有效）</p>
     */
    public String getBanExpiredTime() {
        return this.BanExpiredTime;
    }

    /**
     * Set <p>阻断过期时间（仅阻断中事件有效）</p>
     * @param BanExpiredTime <p>阻断过期时间（仅阻断中事件有效）</p>
     */
    public void setBanExpiredTime(String BanExpiredTime) {
        this.BanExpiredTime = BanExpiredTime;
    }

    /**
     * Get <p>IP分析</p> 
     * @return IPAnalyse <p>IP分析</p>
     */
    public IPAnalyse getIPAnalyse() {
        return this.IPAnalyse;
    }

    /**
     * Set <p>IP分析</p>
     * @param IPAnalyse <p>IP分析</p>
     */
    public void setIPAnalyse(IPAnalyse IPAnalyse) {
        this.IPAnalyse = IPAnalyse;
    }

    /**
     * Get <p>机器类型</p> 
     * @return MachineType <p>机器类型</p>
     */
    public String getMachineType() {
        return this.MachineType;
    }

    /**
     * Set <p>机器类型</p>
     * @param MachineType <p>机器类型</p>
     */
    public void setMachineType(String MachineType) {
        this.MachineType = MachineType;
    }

    public BruteAttackInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BruteAttackInfo(BruteAttackInfo source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Uuid != null) {
            this.Uuid = new String(source.Uuid);
        }
        if (source.MachineIp != null) {
            this.MachineIp = new String(source.MachineIp);
        }
        if (source.MachineName != null) {
            this.MachineName = new String(source.MachineName);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.SrcIp != null) {
            this.SrcIp = new String(source.SrcIp);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Country != null) {
            this.Country = new Long(source.Country);
        }
        if (source.City != null) {
            this.City = new Long(source.City);
        }
        if (source.Province != null) {
            this.Province = new Long(source.Province);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.BanStatus != null) {
            this.BanStatus = new Long(source.BanStatus);
        }
        if (source.EventType != null) {
            this.EventType = new Long(source.EventType);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.Quuid != null) {
            this.Quuid = new String(source.Quuid);
        }
        if (source.IsProVersion != null) {
            this.IsProVersion = new Boolean(source.IsProVersion);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.DataStatus != null) {
            this.DataStatus = new Long(source.DataStatus);
        }
        if (source.MachineExtraInfo != null) {
            this.MachineExtraInfo = new MachineExtraInfo(source.MachineExtraInfo);
        }
        if (source.Location != null) {
            this.Location = new String(source.Location);
        }
        if (source.RiskLevel != null) {
            this.RiskLevel = new Long(source.RiskLevel);
        }
        if (source.DataFrom != null) {
            this.DataFrom = new Long(source.DataFrom);
        }
        if (source.AttackStatusDesc != null) {
            this.AttackStatusDesc = new String(source.AttackStatusDesc);
        }
        if (source.BanExpiredTime != null) {
            this.BanExpiredTime = new String(source.BanExpiredTime);
        }
        if (source.IPAnalyse != null) {
            this.IPAnalyse = new IPAnalyse(source.IPAnalyse);
        }
        if (source.MachineType != null) {
            this.MachineType = new String(source.MachineType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Uuid", this.Uuid);
        this.setParamSimple(map, prefix + "MachineIp", this.MachineIp);
        this.setParamSimple(map, prefix + "MachineName", this.MachineName);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "SrcIp", this.SrcIp);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Country", this.Country);
        this.setParamSimple(map, prefix + "City", this.City);
        this.setParamSimple(map, prefix + "Province", this.Province);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "BanStatus", this.BanStatus);
        this.setParamSimple(map, prefix + "EventType", this.EventType);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamSimple(map, prefix + "Quuid", this.Quuid);
        this.setParamSimple(map, prefix + "IsProVersion", this.IsProVersion);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "DataStatus", this.DataStatus);
        this.setParamObj(map, prefix + "MachineExtraInfo.", this.MachineExtraInfo);
        this.setParamSimple(map, prefix + "Location", this.Location);
        this.setParamSimple(map, prefix + "RiskLevel", this.RiskLevel);
        this.setParamSimple(map, prefix + "DataFrom", this.DataFrom);
        this.setParamSimple(map, prefix + "AttackStatusDesc", this.AttackStatusDesc);
        this.setParamSimple(map, prefix + "BanExpiredTime", this.BanExpiredTime);
        this.setParamObj(map, prefix + "IPAnalyse.", this.IPAnalyse);
        this.setParamSimple(map, prefix + "MachineType", this.MachineType);

    }
}

