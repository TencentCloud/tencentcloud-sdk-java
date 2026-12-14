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

public class SearchSessionRequest extends AbstractModel {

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
    * <p>用户名，长度不超过20</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>账号，长度不超过64</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
    * <p>来源Ip</p>
    */
    @SerializedName("FromIp")
    @Expose
    private String FromIp;

    /**
    * <p>搜索区间的开始时间。若入参是Id，则非必传，否则为必传。</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>搜索区间的结束时间</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>会话协议类型，只能是1、2、3或4 对应关系为1-tui 2-gui 3-file 4-数据库。若入参是Id，则非必传，否则为必传。</p>
    */
    @SerializedName("Kind")
    @Expose
    private Long Kind;

    /**
    * <p>偏移量</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>分页的页内记录数，默认为20，最大200</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>姓名，长度不超过20</p>
    */
    @SerializedName("RealName")
    @Expose
    private String RealName;

    /**
    * <p>主机名，长度不超过64</p>
    */
    @SerializedName("DeviceName")
    @Expose
    private String DeviceName;

    /**
    * <p>状态，1为活跃，2为结束，3为强制离线，4为其他错误，5暂停会话</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>状态，1为活跃，2为结束，3为强制离线</p>
    */
    @SerializedName("StatusSet")
    @Expose
    private Long [] StatusSet;

    /**
    * <p>会话Id</p><p>若该字段有设置值，则其他入参字段不作为搜索依据，仅按照入参Id作为过滤条件搜索会话</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>应用资产类型, 1-web</p>
    */
    @SerializedName("AppAssetKindSet")
    @Expose
    private Long [] AppAssetKindSet;

    /**
    * <p>应用资产Url</p>
    */
    @SerializedName("AppAssetUrl")
    @Expose
    private String AppAssetUrl;

    /**
    * <p>资产类型</p>
    */
    @SerializedName("DeviceKind")
    @Expose
    private String DeviceKind;

    /**
    * <p>资产类型 Linux, EKS,TKE</p>
    */
    @SerializedName("DeviceKindSet")
    @Expose
    private String [] DeviceKindSet;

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
     * Get <p>用户名，长度不超过20</p> 
     * @return UserName <p>用户名，长度不超过20</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>用户名，长度不超过20</p>
     * @param UserName <p>用户名，长度不超过20</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>账号，长度不超过64</p> 
     * @return Account <p>账号，长度不超过64</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>账号，长度不超过64</p>
     * @param Account <p>账号，长度不超过64</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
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
     * Get <p>搜索区间的开始时间。若入参是Id，则非必传，否则为必传。</p> 
     * @return StartTime <p>搜索区间的开始时间。若入参是Id，则非必传，否则为必传。</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>搜索区间的开始时间。若入参是Id，则非必传，否则为必传。</p>
     * @param StartTime <p>搜索区间的开始时间。若入参是Id，则非必传，否则为必传。</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>搜索区间的结束时间</p> 
     * @return EndTime <p>搜索区间的结束时间</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>搜索区间的结束时间</p>
     * @param EndTime <p>搜索区间的结束时间</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>会话协议类型，只能是1、2、3或4 对应关系为1-tui 2-gui 3-file 4-数据库。若入参是Id，则非必传，否则为必传。</p> 
     * @return Kind <p>会话协议类型，只能是1、2、3或4 对应关系为1-tui 2-gui 3-file 4-数据库。若入参是Id，则非必传，否则为必传。</p>
     */
    public Long getKind() {
        return this.Kind;
    }

    /**
     * Set <p>会话协议类型，只能是1、2、3或4 对应关系为1-tui 2-gui 3-file 4-数据库。若入参是Id，则非必传，否则为必传。</p>
     * @param Kind <p>会话协议类型，只能是1、2、3或4 对应关系为1-tui 2-gui 3-file 4-数据库。若入参是Id，则非必传，否则为必传。</p>
     */
    public void setKind(Long Kind) {
        this.Kind = Kind;
    }

    /**
     * Get <p>偏移量</p> 
     * @return Offset <p>偏移量</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>偏移量</p>
     * @param Offset <p>偏移量</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>分页的页内记录数，默认为20，最大200</p> 
     * @return Limit <p>分页的页内记录数，默认为20，最大200</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页的页内记录数，默认为20，最大200</p>
     * @param Limit <p>分页的页内记录数，默认为20，最大200</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>姓名，长度不超过20</p> 
     * @return RealName <p>姓名，长度不超过20</p>
     */
    public String getRealName() {
        return this.RealName;
    }

    /**
     * Set <p>姓名，长度不超过20</p>
     * @param RealName <p>姓名，长度不超过20</p>
     */
    public void setRealName(String RealName) {
        this.RealName = RealName;
    }

    /**
     * Get <p>主机名，长度不超过64</p> 
     * @return DeviceName <p>主机名，长度不超过64</p>
     */
    public String getDeviceName() {
        return this.DeviceName;
    }

    /**
     * Set <p>主机名，长度不超过64</p>
     * @param DeviceName <p>主机名，长度不超过64</p>
     */
    public void setDeviceName(String DeviceName) {
        this.DeviceName = DeviceName;
    }

    /**
     * Get <p>状态，1为活跃，2为结束，3为强制离线，4为其他错误，5暂停会话</p> 
     * @return Status <p>状态，1为活跃，2为结束，3为强制离线，4为其他错误，5暂停会话</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态，1为活跃，2为结束，3为强制离线，4为其他错误，5暂停会话</p>
     * @param Status <p>状态，1为活跃，2为结束，3为强制离线，4为其他错误，5暂停会话</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>状态，1为活跃，2为结束，3为强制离线</p> 
     * @return StatusSet <p>状态，1为活跃，2为结束，3为强制离线</p>
     */
    public Long [] getStatusSet() {
        return this.StatusSet;
    }

    /**
     * Set <p>状态，1为活跃，2为结束，3为强制离线</p>
     * @param StatusSet <p>状态，1为活跃，2为结束，3为强制离线</p>
     */
    public void setStatusSet(Long [] StatusSet) {
        this.StatusSet = StatusSet;
    }

    /**
     * Get <p>会话Id</p><p>若该字段有设置值，则其他入参字段不作为搜索依据，仅按照入参Id作为过滤条件搜索会话</p> 
     * @return Id <p>会话Id</p><p>若该字段有设置值，则其他入参字段不作为搜索依据，仅按照入参Id作为过滤条件搜索会话</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>会话Id</p><p>若该字段有设置值，则其他入参字段不作为搜索依据，仅按照入参Id作为过滤条件搜索会话</p>
     * @param Id <p>会话Id</p><p>若该字段有设置值，则其他入参字段不作为搜索依据，仅按照入参Id作为过滤条件搜索会话</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>应用资产类型, 1-web</p> 
     * @return AppAssetKindSet <p>应用资产类型, 1-web</p>
     */
    public Long [] getAppAssetKindSet() {
        return this.AppAssetKindSet;
    }

    /**
     * Set <p>应用资产类型, 1-web</p>
     * @param AppAssetKindSet <p>应用资产类型, 1-web</p>
     */
    public void setAppAssetKindSet(Long [] AppAssetKindSet) {
        this.AppAssetKindSet = AppAssetKindSet;
    }

    /**
     * Get <p>应用资产Url</p> 
     * @return AppAssetUrl <p>应用资产Url</p>
     */
    public String getAppAssetUrl() {
        return this.AppAssetUrl;
    }

    /**
     * Set <p>应用资产Url</p>
     * @param AppAssetUrl <p>应用资产Url</p>
     */
    public void setAppAssetUrl(String AppAssetUrl) {
        this.AppAssetUrl = AppAssetUrl;
    }

    /**
     * Get <p>资产类型</p> 
     * @return DeviceKind <p>资产类型</p>
     */
    public String getDeviceKind() {
        return this.DeviceKind;
    }

    /**
     * Set <p>资产类型</p>
     * @param DeviceKind <p>资产类型</p>
     */
    public void setDeviceKind(String DeviceKind) {
        this.DeviceKind = DeviceKind;
    }

    /**
     * Get <p>资产类型 Linux, EKS,TKE</p> 
     * @return DeviceKindSet <p>资产类型 Linux, EKS,TKE</p>
     */
    public String [] getDeviceKindSet() {
        return this.DeviceKindSet;
    }

    /**
     * Set <p>资产类型 Linux, EKS,TKE</p>
     * @param DeviceKindSet <p>资产类型 Linux, EKS,TKE</p>
     */
    public void setDeviceKindSet(String [] DeviceKindSet) {
        this.DeviceKindSet = DeviceKindSet;
    }

    public SearchSessionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchSessionRequest(SearchSessionRequest source) {
        if (source.PrivateIp != null) {
            this.PrivateIp = new String(source.PrivateIp);
        }
        if (source.PublicIp != null) {
            this.PublicIp = new String(source.PublicIp);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
        if (source.FromIp != null) {
            this.FromIp = new String(source.FromIp);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Kind != null) {
            this.Kind = new Long(source.Kind);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.RealName != null) {
            this.RealName = new String(source.RealName);
        }
        if (source.DeviceName != null) {
            this.DeviceName = new String(source.DeviceName);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.StatusSet != null) {
            this.StatusSet = new Long[source.StatusSet.length];
            for (int i = 0; i < source.StatusSet.length; i++) {
                this.StatusSet[i] = new Long(source.StatusSet[i]);
            }
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.AppAssetKindSet != null) {
            this.AppAssetKindSet = new Long[source.AppAssetKindSet.length];
            for (int i = 0; i < source.AppAssetKindSet.length; i++) {
                this.AppAssetKindSet[i] = new Long(source.AppAssetKindSet[i]);
            }
        }
        if (source.AppAssetUrl != null) {
            this.AppAssetUrl = new String(source.AppAssetUrl);
        }
        if (source.DeviceKind != null) {
            this.DeviceKind = new String(source.DeviceKind);
        }
        if (source.DeviceKindSet != null) {
            this.DeviceKindSet = new String[source.DeviceKindSet.length];
            for (int i = 0; i < source.DeviceKindSet.length; i++) {
                this.DeviceKindSet[i] = new String(source.DeviceKindSet[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrivateIp", this.PrivateIp);
        this.setParamSimple(map, prefix + "PublicIp", this.PublicIp);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "Account", this.Account);
        this.setParamSimple(map, prefix + "FromIp", this.FromIp);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Kind", this.Kind);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "RealName", this.RealName);
        this.setParamSimple(map, prefix + "DeviceName", this.DeviceName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArraySimple(map, prefix + "StatusSet.", this.StatusSet);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamArraySimple(map, prefix + "AppAssetKindSet.", this.AppAssetKindSet);
        this.setParamSimple(map, prefix + "AppAssetUrl", this.AppAssetUrl);
        this.setParamSimple(map, prefix + "DeviceKind", this.DeviceKind);
        this.setParamArraySimple(map, prefix + "DeviceKindSet.", this.DeviceKindSet);

    }
}

