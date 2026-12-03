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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeviceNetInfo extends AbstractModel {

    /**
    * <p>网络类型：<br>0:数据<br>1:Wi-Fi<br>2:有线</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>启用/禁用</p>
    */
    @SerializedName("DataEnable")
    @Expose
    private Boolean DataEnable;

    /**
    * <p>上行限速，单位bps</p>
    */
    @SerializedName("UploadLimit")
    @Expose
    private String UploadLimit;

    /**
    * <p>下行限速，单位bps</p>
    */
    @SerializedName("DownloadLimit")
    @Expose
    private String DownloadLimit;

    /**
    * <p>接收实时速率</p><p>单位：bps</p>
    */
    @SerializedName("DataRx")
    @Expose
    private Long DataRx;

    /**
    * <p>发送实时速率</p><p>单位：bps</p>
    */
    @SerializedName("DataTx")
    @Expose
    private Long DataTx;

    /**
    * <p>运营商类型：<br>1: 中国移动；<br>2: 中国电信;<br>3: 中国联通</p>
    */
    @SerializedName("Vendor")
    @Expose
    private Long Vendor;

    /**
    * <p>连接状态：<br>0:无连接<br>1:连接中<br>2:已连接</p>
    */
    @SerializedName("State")
    @Expose
    private Long State;

    /**
    * <p>公网IP</p>
    */
    @SerializedName("PublicIp")
    @Expose
    private String PublicIp;

    /**
    * <p>信号强度/单位：dbm</p>
    */
    @SerializedName("SignalStrength")
    @Expose
    private Long SignalStrength;

    /**
    * <p>数据网络类型：<br>-1 ：无效值<br>2：2G<br>3：3G<br>4：4G<br>5：5G</p>
    */
    @SerializedName("Rat")
    @Expose
    private Long Rat;

    /**
    * <p>网卡名</p>
    */
    @SerializedName("NetInfoName")
    @Expose
    private String NetInfoName;

    /**
    * <p>下行实时速率（浮点数类型代替上一版本DataRx的整型）</p><p>单位：bps</p>
    */
    @SerializedName("DownRate")
    @Expose
    private Float DownRate;

    /**
    * <p>上行实时速率（浮点数类型代替上一版本TxRate的整型）</p><p>单位：bps</p>
    */
    @SerializedName("UpRate")
    @Expose
    private Float UpRate;

    /**
     * Get <p>网络类型：<br>0:数据<br>1:Wi-Fi<br>2:有线</p> 
     * @return Type <p>网络类型：<br>0:数据<br>1:Wi-Fi<br>2:有线</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>网络类型：<br>0:数据<br>1:Wi-Fi<br>2:有线</p>
     * @param Type <p>网络类型：<br>0:数据<br>1:Wi-Fi<br>2:有线</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>启用/禁用</p> 
     * @return DataEnable <p>启用/禁用</p>
     */
    public Boolean getDataEnable() {
        return this.DataEnable;
    }

    /**
     * Set <p>启用/禁用</p>
     * @param DataEnable <p>启用/禁用</p>
     */
    public void setDataEnable(Boolean DataEnable) {
        this.DataEnable = DataEnable;
    }

    /**
     * Get <p>上行限速，单位bps</p> 
     * @return UploadLimit <p>上行限速，单位bps</p>
     */
    public String getUploadLimit() {
        return this.UploadLimit;
    }

    /**
     * Set <p>上行限速，单位bps</p>
     * @param UploadLimit <p>上行限速，单位bps</p>
     */
    public void setUploadLimit(String UploadLimit) {
        this.UploadLimit = UploadLimit;
    }

    /**
     * Get <p>下行限速，单位bps</p> 
     * @return DownloadLimit <p>下行限速，单位bps</p>
     */
    public String getDownloadLimit() {
        return this.DownloadLimit;
    }

    /**
     * Set <p>下行限速，单位bps</p>
     * @param DownloadLimit <p>下行限速，单位bps</p>
     */
    public void setDownloadLimit(String DownloadLimit) {
        this.DownloadLimit = DownloadLimit;
    }

    /**
     * Get <p>接收实时速率</p><p>单位：bps</p> 
     * @return DataRx <p>接收实时速率</p><p>单位：bps</p>
     */
    public Long getDataRx() {
        return this.DataRx;
    }

    /**
     * Set <p>接收实时速率</p><p>单位：bps</p>
     * @param DataRx <p>接收实时速率</p><p>单位：bps</p>
     */
    public void setDataRx(Long DataRx) {
        this.DataRx = DataRx;
    }

    /**
     * Get <p>发送实时速率</p><p>单位：bps</p> 
     * @return DataTx <p>发送实时速率</p><p>单位：bps</p>
     */
    public Long getDataTx() {
        return this.DataTx;
    }

    /**
     * Set <p>发送实时速率</p><p>单位：bps</p>
     * @param DataTx <p>发送实时速率</p><p>单位：bps</p>
     */
    public void setDataTx(Long DataTx) {
        this.DataTx = DataTx;
    }

    /**
     * Get <p>运营商类型：<br>1: 中国移动；<br>2: 中国电信;<br>3: 中国联通</p> 
     * @return Vendor <p>运营商类型：<br>1: 中国移动；<br>2: 中国电信;<br>3: 中国联通</p>
     */
    public Long getVendor() {
        return this.Vendor;
    }

    /**
     * Set <p>运营商类型：<br>1: 中国移动；<br>2: 中国电信;<br>3: 中国联通</p>
     * @param Vendor <p>运营商类型：<br>1: 中国移动；<br>2: 中国电信;<br>3: 中国联通</p>
     */
    public void setVendor(Long Vendor) {
        this.Vendor = Vendor;
    }

    /**
     * Get <p>连接状态：<br>0:无连接<br>1:连接中<br>2:已连接</p> 
     * @return State <p>连接状态：<br>0:无连接<br>1:连接中<br>2:已连接</p>
     */
    public Long getState() {
        return this.State;
    }

    /**
     * Set <p>连接状态：<br>0:无连接<br>1:连接中<br>2:已连接</p>
     * @param State <p>连接状态：<br>0:无连接<br>1:连接中<br>2:已连接</p>
     */
    public void setState(Long State) {
        this.State = State;
    }

    /**
     * Get <p>公网IP</p> 
     * @return PublicIp <p>公网IP</p>
     */
    public String getPublicIp() {
        return this.PublicIp;
    }

    /**
     * Set <p>公网IP</p>
     * @param PublicIp <p>公网IP</p>
     */
    public void setPublicIp(String PublicIp) {
        this.PublicIp = PublicIp;
    }

    /**
     * Get <p>信号强度/单位：dbm</p> 
     * @return SignalStrength <p>信号强度/单位：dbm</p>
     */
    public Long getSignalStrength() {
        return this.SignalStrength;
    }

    /**
     * Set <p>信号强度/单位：dbm</p>
     * @param SignalStrength <p>信号强度/单位：dbm</p>
     */
    public void setSignalStrength(Long SignalStrength) {
        this.SignalStrength = SignalStrength;
    }

    /**
     * Get <p>数据网络类型：<br>-1 ：无效值<br>2：2G<br>3：3G<br>4：4G<br>5：5G</p> 
     * @return Rat <p>数据网络类型：<br>-1 ：无效值<br>2：2G<br>3：3G<br>4：4G<br>5：5G</p>
     */
    public Long getRat() {
        return this.Rat;
    }

    /**
     * Set <p>数据网络类型：<br>-1 ：无效值<br>2：2G<br>3：3G<br>4：4G<br>5：5G</p>
     * @param Rat <p>数据网络类型：<br>-1 ：无效值<br>2：2G<br>3：3G<br>4：4G<br>5：5G</p>
     */
    public void setRat(Long Rat) {
        this.Rat = Rat;
    }

    /**
     * Get <p>网卡名</p> 
     * @return NetInfoName <p>网卡名</p>
     */
    public String getNetInfoName() {
        return this.NetInfoName;
    }

    /**
     * Set <p>网卡名</p>
     * @param NetInfoName <p>网卡名</p>
     */
    public void setNetInfoName(String NetInfoName) {
        this.NetInfoName = NetInfoName;
    }

    /**
     * Get <p>下行实时速率（浮点数类型代替上一版本DataRx的整型）</p><p>单位：bps</p> 
     * @return DownRate <p>下行实时速率（浮点数类型代替上一版本DataRx的整型）</p><p>单位：bps</p>
     */
    public Float getDownRate() {
        return this.DownRate;
    }

    /**
     * Set <p>下行实时速率（浮点数类型代替上一版本DataRx的整型）</p><p>单位：bps</p>
     * @param DownRate <p>下行实时速率（浮点数类型代替上一版本DataRx的整型）</p><p>单位：bps</p>
     */
    public void setDownRate(Float DownRate) {
        this.DownRate = DownRate;
    }

    /**
     * Get <p>上行实时速率（浮点数类型代替上一版本TxRate的整型）</p><p>单位：bps</p> 
     * @return UpRate <p>上行实时速率（浮点数类型代替上一版本TxRate的整型）</p><p>单位：bps</p>
     */
    public Float getUpRate() {
        return this.UpRate;
    }

    /**
     * Set <p>上行实时速率（浮点数类型代替上一版本TxRate的整型）</p><p>单位：bps</p>
     * @param UpRate <p>上行实时速率（浮点数类型代替上一版本TxRate的整型）</p><p>单位：bps</p>
     */
    public void setUpRate(Float UpRate) {
        this.UpRate = UpRate;
    }

    public DeviceNetInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeviceNetInfo(DeviceNetInfo source) {
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.DataEnable != null) {
            this.DataEnable = new Boolean(source.DataEnable);
        }
        if (source.UploadLimit != null) {
            this.UploadLimit = new String(source.UploadLimit);
        }
        if (source.DownloadLimit != null) {
            this.DownloadLimit = new String(source.DownloadLimit);
        }
        if (source.DataRx != null) {
            this.DataRx = new Long(source.DataRx);
        }
        if (source.DataTx != null) {
            this.DataTx = new Long(source.DataTx);
        }
        if (source.Vendor != null) {
            this.Vendor = new Long(source.Vendor);
        }
        if (source.State != null) {
            this.State = new Long(source.State);
        }
        if (source.PublicIp != null) {
            this.PublicIp = new String(source.PublicIp);
        }
        if (source.SignalStrength != null) {
            this.SignalStrength = new Long(source.SignalStrength);
        }
        if (source.Rat != null) {
            this.Rat = new Long(source.Rat);
        }
        if (source.NetInfoName != null) {
            this.NetInfoName = new String(source.NetInfoName);
        }
        if (source.DownRate != null) {
            this.DownRate = new Float(source.DownRate);
        }
        if (source.UpRate != null) {
            this.UpRate = new Float(source.UpRate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "DataEnable", this.DataEnable);
        this.setParamSimple(map, prefix + "UploadLimit", this.UploadLimit);
        this.setParamSimple(map, prefix + "DownloadLimit", this.DownloadLimit);
        this.setParamSimple(map, prefix + "DataRx", this.DataRx);
        this.setParamSimple(map, prefix + "DataTx", this.DataTx);
        this.setParamSimple(map, prefix + "Vendor", this.Vendor);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "PublicIp", this.PublicIp);
        this.setParamSimple(map, prefix + "SignalStrength", this.SignalStrength);
        this.setParamSimple(map, prefix + "Rat", this.Rat);
        this.setParamSimple(map, prefix + "NetInfoName", this.NetInfoName);
        this.setParamSimple(map, prefix + "DownRate", this.DownRate);
        this.setParamSimple(map, prefix + "UpRate", this.UpRate);

    }
}

