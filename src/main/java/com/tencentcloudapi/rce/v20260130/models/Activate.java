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
package com.tencentcloudapi.rce.v20260130.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Activate extends AbstractModel {

    /**
    * 广告激活类型。示例：first_install（首次安装）、reinstall（重复安装）、upgrade（升级）
    */
    @SerializedName("ActivationType")
    @Expose
    private String ActivationType;

    /**
    * 广告主标识
    */
    @SerializedName("AdvertiserId")
    @Expose
    private String AdvertiserId;

    /**
    * 广告标识符，如 OAID、IDFA、CAID 的值
    */
    @SerializedName("AdvertisingId")
    @Expose
    private String AdvertisingId;

    /**
    * 广告标识符类型。示例：OAID、IDFA、CAID
    */
    @SerializedName("AdvertisingType")
    @Expose
    private String AdvertisingType;

    /**
    * 广告结算方式。示例：CPA、CPC、CPI、CPS、oCPX
    */
    @SerializedName("BillingType")
    @Expose
    private String BillingType;

    /**
    * 广告系列ID
    */
    @SerializedName("CampaignId")
    @Expose
    private String CampaignId;

    /**
    * 广告渠道标识（媒体/联盟/应用市场）
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * 广告渠道类型。示例：feed、app_store、alliance、agency、own
    */
    @SerializedName("ChannelType")
    @Expose
    private String ChannelType;

    /**
    * 媒体点击标识
    */
    @SerializedName("ClickId")
    @Expose
    private String ClickId;

    /**
    * 广告点击时间，毫秒级时间戳
    */
    @SerializedName("ClickTimestamp")
    @Expose
    private Long ClickTimestamp;

    /**
    * 与RCE-PRO约定的定制化信息。为K:V格式的对象数组
    */
    @SerializedName("Cust")
    @Expose
    private Cust [] Cust;

    /**
    * 应用启动时间，毫秒级时间戳
    */
    @SerializedName("InstallTimestamp")
    @Expose
    private Long InstallTimestamp;

    /**
    * 广告子渠道标识（子渠道/渠道包）
    */
    @SerializedName("SubChannelId")
    @Expose
    private String SubChannelId;

    /**
     * Get 广告激活类型。示例：first_install（首次安装）、reinstall（重复安装）、upgrade（升级） 
     * @return ActivationType 广告激活类型。示例：first_install（首次安装）、reinstall（重复安装）、upgrade（升级）
     */
    public String getActivationType() {
        return this.ActivationType;
    }

    /**
     * Set 广告激活类型。示例：first_install（首次安装）、reinstall（重复安装）、upgrade（升级）
     * @param ActivationType 广告激活类型。示例：first_install（首次安装）、reinstall（重复安装）、upgrade（升级）
     */
    public void setActivationType(String ActivationType) {
        this.ActivationType = ActivationType;
    }

    /**
     * Get 广告主标识 
     * @return AdvertiserId 广告主标识
     */
    public String getAdvertiserId() {
        return this.AdvertiserId;
    }

    /**
     * Set 广告主标识
     * @param AdvertiserId 广告主标识
     */
    public void setAdvertiserId(String AdvertiserId) {
        this.AdvertiserId = AdvertiserId;
    }

    /**
     * Get 广告标识符，如 OAID、IDFA、CAID 的值 
     * @return AdvertisingId 广告标识符，如 OAID、IDFA、CAID 的值
     */
    public String getAdvertisingId() {
        return this.AdvertisingId;
    }

    /**
     * Set 广告标识符，如 OAID、IDFA、CAID 的值
     * @param AdvertisingId 广告标识符，如 OAID、IDFA、CAID 的值
     */
    public void setAdvertisingId(String AdvertisingId) {
        this.AdvertisingId = AdvertisingId;
    }

    /**
     * Get 广告标识符类型。示例：OAID、IDFA、CAID 
     * @return AdvertisingType 广告标识符类型。示例：OAID、IDFA、CAID
     */
    public String getAdvertisingType() {
        return this.AdvertisingType;
    }

    /**
     * Set 广告标识符类型。示例：OAID、IDFA、CAID
     * @param AdvertisingType 广告标识符类型。示例：OAID、IDFA、CAID
     */
    public void setAdvertisingType(String AdvertisingType) {
        this.AdvertisingType = AdvertisingType;
    }

    /**
     * Get 广告结算方式。示例：CPA、CPC、CPI、CPS、oCPX 
     * @return BillingType 广告结算方式。示例：CPA、CPC、CPI、CPS、oCPX
     */
    public String getBillingType() {
        return this.BillingType;
    }

    /**
     * Set 广告结算方式。示例：CPA、CPC、CPI、CPS、oCPX
     * @param BillingType 广告结算方式。示例：CPA、CPC、CPI、CPS、oCPX
     */
    public void setBillingType(String BillingType) {
        this.BillingType = BillingType;
    }

    /**
     * Get 广告系列ID 
     * @return CampaignId 广告系列ID
     */
    public String getCampaignId() {
        return this.CampaignId;
    }

    /**
     * Set 广告系列ID
     * @param CampaignId 广告系列ID
     */
    public void setCampaignId(String CampaignId) {
        this.CampaignId = CampaignId;
    }

    /**
     * Get 广告渠道标识（媒体/联盟/应用市场） 
     * @return ChannelId 广告渠道标识（媒体/联盟/应用市场）
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set 广告渠道标识（媒体/联盟/应用市场）
     * @param ChannelId 广告渠道标识（媒体/联盟/应用市场）
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get 广告渠道类型。示例：feed、app_store、alliance、agency、own 
     * @return ChannelType 广告渠道类型。示例：feed、app_store、alliance、agency、own
     */
    public String getChannelType() {
        return this.ChannelType;
    }

    /**
     * Set 广告渠道类型。示例：feed、app_store、alliance、agency、own
     * @param ChannelType 广告渠道类型。示例：feed、app_store、alliance、agency、own
     */
    public void setChannelType(String ChannelType) {
        this.ChannelType = ChannelType;
    }

    /**
     * Get 媒体点击标识 
     * @return ClickId 媒体点击标识
     */
    public String getClickId() {
        return this.ClickId;
    }

    /**
     * Set 媒体点击标识
     * @param ClickId 媒体点击标识
     */
    public void setClickId(String ClickId) {
        this.ClickId = ClickId;
    }

    /**
     * Get 广告点击时间，毫秒级时间戳 
     * @return ClickTimestamp 广告点击时间，毫秒级时间戳
     */
    public Long getClickTimestamp() {
        return this.ClickTimestamp;
    }

    /**
     * Set 广告点击时间，毫秒级时间戳
     * @param ClickTimestamp 广告点击时间，毫秒级时间戳
     */
    public void setClickTimestamp(Long ClickTimestamp) {
        this.ClickTimestamp = ClickTimestamp;
    }

    /**
     * Get 与RCE-PRO约定的定制化信息。为K:V格式的对象数组 
     * @return Cust 与RCE-PRO约定的定制化信息。为K:V格式的对象数组
     */
    public Cust [] getCust() {
        return this.Cust;
    }

    /**
     * Set 与RCE-PRO约定的定制化信息。为K:V格式的对象数组
     * @param Cust 与RCE-PRO约定的定制化信息。为K:V格式的对象数组
     */
    public void setCust(Cust [] Cust) {
        this.Cust = Cust;
    }

    /**
     * Get 应用启动时间，毫秒级时间戳 
     * @return InstallTimestamp 应用启动时间，毫秒级时间戳
     */
    public Long getInstallTimestamp() {
        return this.InstallTimestamp;
    }

    /**
     * Set 应用启动时间，毫秒级时间戳
     * @param InstallTimestamp 应用启动时间，毫秒级时间戳
     */
    public void setInstallTimestamp(Long InstallTimestamp) {
        this.InstallTimestamp = InstallTimestamp;
    }

    /**
     * Get 广告子渠道标识（子渠道/渠道包） 
     * @return SubChannelId 广告子渠道标识（子渠道/渠道包）
     */
    public String getSubChannelId() {
        return this.SubChannelId;
    }

    /**
     * Set 广告子渠道标识（子渠道/渠道包）
     * @param SubChannelId 广告子渠道标识（子渠道/渠道包）
     */
    public void setSubChannelId(String SubChannelId) {
        this.SubChannelId = SubChannelId;
    }

    public Activate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Activate(Activate source) {
        if (source.ActivationType != null) {
            this.ActivationType = new String(source.ActivationType);
        }
        if (source.AdvertiserId != null) {
            this.AdvertiserId = new String(source.AdvertiserId);
        }
        if (source.AdvertisingId != null) {
            this.AdvertisingId = new String(source.AdvertisingId);
        }
        if (source.AdvertisingType != null) {
            this.AdvertisingType = new String(source.AdvertisingType);
        }
        if (source.BillingType != null) {
            this.BillingType = new String(source.BillingType);
        }
        if (source.CampaignId != null) {
            this.CampaignId = new String(source.CampaignId);
        }
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.ChannelType != null) {
            this.ChannelType = new String(source.ChannelType);
        }
        if (source.ClickId != null) {
            this.ClickId = new String(source.ClickId);
        }
        if (source.ClickTimestamp != null) {
            this.ClickTimestamp = new Long(source.ClickTimestamp);
        }
        if (source.Cust != null) {
            this.Cust = new Cust[source.Cust.length];
            for (int i = 0; i < source.Cust.length; i++) {
                this.Cust[i] = new Cust(source.Cust[i]);
            }
        }
        if (source.InstallTimestamp != null) {
            this.InstallTimestamp = new Long(source.InstallTimestamp);
        }
        if (source.SubChannelId != null) {
            this.SubChannelId = new String(source.SubChannelId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ActivationType", this.ActivationType);
        this.setParamSimple(map, prefix + "AdvertiserId", this.AdvertiserId);
        this.setParamSimple(map, prefix + "AdvertisingId", this.AdvertisingId);
        this.setParamSimple(map, prefix + "AdvertisingType", this.AdvertisingType);
        this.setParamSimple(map, prefix + "BillingType", this.BillingType);
        this.setParamSimple(map, prefix + "CampaignId", this.CampaignId);
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "ChannelType", this.ChannelType);
        this.setParamSimple(map, prefix + "ClickId", this.ClickId);
        this.setParamSimple(map, prefix + "ClickTimestamp", this.ClickTimestamp);
        this.setParamArrayObj(map, prefix + "Cust.", this.Cust);
        this.setParamSimple(map, prefix + "InstallTimestamp", this.InstallTimestamp);
        this.setParamSimple(map, prefix + "SubChannelId", this.SubChannelId);

    }
}

