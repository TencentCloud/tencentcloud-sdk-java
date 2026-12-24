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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UserSecurityLakeInfo extends AbstractModel {

    /**
    * APPID
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * UIN
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * 账号昵称
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * 所属部分
    */
    @SerializedName("NodeName")
    @Expose
    private String NodeName;

    /**
    * 账号下日志接入量
    */
    @SerializedName("LogIngestion")
    @Expose
    private Long LogIngestion;

    /**
    * 账号下日志存储量
    */
    @SerializedName("LogStorage")
    @Expose
    private Long LogStorage;

    /**
    * 是否被共享，1-被共享，2-未被共享
    */
    @SerializedName("IsShared")
    @Expose
    private Long IsShared;

    /**
    * 是否单独购买，1-单独购买，2-未单独购买
    */
    @SerializedName("IsSelfBuy")
    @Expose
    private Long IsSelfBuy;

    /**
    * 配额来源账号
    */
    @SerializedName("ShareFromAppID")
    @Expose
    private Long ShareFromAppID;

    /**
    * 是否隔离中
    */
    @SerializedName("IsIsolating")
    @Expose
    private Boolean IsIsolating;

    /**
    * 是否清理中
    */
    @SerializedName("IsDataCleaning")
    @Expose
    private Boolean IsDataCleaning;

    /**
    * 云类型
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
     * Get APPID 
     * @return AppID APPID
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set APPID
     * @param AppID APPID
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get UIN 
     * @return Uin UIN
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set UIN
     * @param Uin UIN
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get 账号昵称 
     * @return NickName 账号昵称
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set 账号昵称
     * @param NickName 账号昵称
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get 所属部分 
     * @return NodeName 所属部分
     */
    public String getNodeName() {
        return this.NodeName;
    }

    /**
     * Set 所属部分
     * @param NodeName 所属部分
     */
    public void setNodeName(String NodeName) {
        this.NodeName = NodeName;
    }

    /**
     * Get 账号下日志接入量 
     * @return LogIngestion 账号下日志接入量
     */
    public Long getLogIngestion() {
        return this.LogIngestion;
    }

    /**
     * Set 账号下日志接入量
     * @param LogIngestion 账号下日志接入量
     */
    public void setLogIngestion(Long LogIngestion) {
        this.LogIngestion = LogIngestion;
    }

    /**
     * Get 账号下日志存储量 
     * @return LogStorage 账号下日志存储量
     */
    public Long getLogStorage() {
        return this.LogStorage;
    }

    /**
     * Set 账号下日志存储量
     * @param LogStorage 账号下日志存储量
     */
    public void setLogStorage(Long LogStorage) {
        this.LogStorage = LogStorage;
    }

    /**
     * Get 是否被共享，1-被共享，2-未被共享 
     * @return IsShared 是否被共享，1-被共享，2-未被共享
     */
    public Long getIsShared() {
        return this.IsShared;
    }

    /**
     * Set 是否被共享，1-被共享，2-未被共享
     * @param IsShared 是否被共享，1-被共享，2-未被共享
     */
    public void setIsShared(Long IsShared) {
        this.IsShared = IsShared;
    }

    /**
     * Get 是否单独购买，1-单独购买，2-未单独购买 
     * @return IsSelfBuy 是否单独购买，1-单独购买，2-未单独购买
     */
    public Long getIsSelfBuy() {
        return this.IsSelfBuy;
    }

    /**
     * Set 是否单独购买，1-单独购买，2-未单独购买
     * @param IsSelfBuy 是否单独购买，1-单独购买，2-未单独购买
     */
    public void setIsSelfBuy(Long IsSelfBuy) {
        this.IsSelfBuy = IsSelfBuy;
    }

    /**
     * Get 配额来源账号 
     * @return ShareFromAppID 配额来源账号
     */
    public Long getShareFromAppID() {
        return this.ShareFromAppID;
    }

    /**
     * Set 配额来源账号
     * @param ShareFromAppID 配额来源账号
     */
    public void setShareFromAppID(Long ShareFromAppID) {
        this.ShareFromAppID = ShareFromAppID;
    }

    /**
     * Get 是否隔离中 
     * @return IsIsolating 是否隔离中
     */
    public Boolean getIsIsolating() {
        return this.IsIsolating;
    }

    /**
     * Set 是否隔离中
     * @param IsIsolating 是否隔离中
     */
    public void setIsIsolating(Boolean IsIsolating) {
        this.IsIsolating = IsIsolating;
    }

    /**
     * Get 是否清理中 
     * @return IsDataCleaning 是否清理中
     */
    public Boolean getIsDataCleaning() {
        return this.IsDataCleaning;
    }

    /**
     * Set 是否清理中
     * @param IsDataCleaning 是否清理中
     */
    public void setIsDataCleaning(Boolean IsDataCleaning) {
        this.IsDataCleaning = IsDataCleaning;
    }

    /**
     * Get 云类型 
     * @return CloudType 云类型
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set 云类型
     * @param CloudType 云类型
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    public UserSecurityLakeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserSecurityLakeInfo(UserSecurityLakeInfo source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.NodeName != null) {
            this.NodeName = new String(source.NodeName);
        }
        if (source.LogIngestion != null) {
            this.LogIngestion = new Long(source.LogIngestion);
        }
        if (source.LogStorage != null) {
            this.LogStorage = new Long(source.LogStorage);
        }
        if (source.IsShared != null) {
            this.IsShared = new Long(source.IsShared);
        }
        if (source.IsSelfBuy != null) {
            this.IsSelfBuy = new Long(source.IsSelfBuy);
        }
        if (source.ShareFromAppID != null) {
            this.ShareFromAppID = new Long(source.ShareFromAppID);
        }
        if (source.IsIsolating != null) {
            this.IsIsolating = new Boolean(source.IsIsolating);
        }
        if (source.IsDataCleaning != null) {
            this.IsDataCleaning = new Boolean(source.IsDataCleaning);
        }
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "NodeName", this.NodeName);
        this.setParamSimple(map, prefix + "LogIngestion", this.LogIngestion);
        this.setParamSimple(map, prefix + "LogStorage", this.LogStorage);
        this.setParamSimple(map, prefix + "IsShared", this.IsShared);
        this.setParamSimple(map, prefix + "IsSelfBuy", this.IsSelfBuy);
        this.setParamSimple(map, prefix + "ShareFromAppID", this.ShareFromAppID);
        this.setParamSimple(map, prefix + "IsIsolating", this.IsIsolating);
        this.setParamSimple(map, prefix + "IsDataCleaning", this.IsDataCleaning);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);

    }
}

