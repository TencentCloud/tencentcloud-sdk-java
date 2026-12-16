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
package com.tencentcloudapi.vpc.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class NatGatewayFlowMonitorDetail extends AbstractModel {

    /**
    * <p>来源<code>IP</code>。</p>
    */
    @SerializedName("PrivateIpAddress")
    @Expose
    private String PrivateIpAddress;

    /**
    * <p>入包量。</p>
    */
    @SerializedName("InPkg")
    @Expose
    private Long InPkg;

    /**
    * <p>出包量。</p>
    */
    @SerializedName("OutPkg")
    @Expose
    private Long OutPkg;

    /**
    * <p>入流量，单位：<code>Byte</code>。</p>
    */
    @SerializedName("InTraffic")
    @Expose
    private Long InTraffic;

    /**
    * <p>出流量，单位：<code>Byte</code>。</p>
    */
    @SerializedName("OutTraffic")
    @Expose
    private Long OutTraffic;

    /**
    * <p>并发连接数。仅标准型nat支持此参数。</p>
    */
    @SerializedName("ConcurrentConnectionCount")
    @Expose
    private Long ConcurrentConnectionCount;

    /**
    * <p>新建连接速率。仅标准型nat支持此参数。</p>
    */
    @SerializedName("NewConnectionRate")
    @Expose
    private Long NewConnectionRate;

    /**
    * <p>入方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示入方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
    */
    @SerializedName("InBandwidthLimit")
    @Expose
    private Float InBandwidthLimit;

    /**
    * <p>出方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示出方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
    */
    @SerializedName("OutBandwidthLimit")
    @Expose
    private Float OutBandwidthLimit;

    /**
     * Get <p>来源<code>IP</code>。</p> 
     * @return PrivateIpAddress <p>来源<code>IP</code>。</p>
     */
    public String getPrivateIpAddress() {
        return this.PrivateIpAddress;
    }

    /**
     * Set <p>来源<code>IP</code>。</p>
     * @param PrivateIpAddress <p>来源<code>IP</code>。</p>
     */
    public void setPrivateIpAddress(String PrivateIpAddress) {
        this.PrivateIpAddress = PrivateIpAddress;
    }

    /**
     * Get <p>入包量。</p> 
     * @return InPkg <p>入包量。</p>
     */
    public Long getInPkg() {
        return this.InPkg;
    }

    /**
     * Set <p>入包量。</p>
     * @param InPkg <p>入包量。</p>
     */
    public void setInPkg(Long InPkg) {
        this.InPkg = InPkg;
    }

    /**
     * Get <p>出包量。</p> 
     * @return OutPkg <p>出包量。</p>
     */
    public Long getOutPkg() {
        return this.OutPkg;
    }

    /**
     * Set <p>出包量。</p>
     * @param OutPkg <p>出包量。</p>
     */
    public void setOutPkg(Long OutPkg) {
        this.OutPkg = OutPkg;
    }

    /**
     * Get <p>入流量，单位：<code>Byte</code>。</p> 
     * @return InTraffic <p>入流量，单位：<code>Byte</code>。</p>
     */
    public Long getInTraffic() {
        return this.InTraffic;
    }

    /**
     * Set <p>入流量，单位：<code>Byte</code>。</p>
     * @param InTraffic <p>入流量，单位：<code>Byte</code>。</p>
     */
    public void setInTraffic(Long InTraffic) {
        this.InTraffic = InTraffic;
    }

    /**
     * Get <p>出流量，单位：<code>Byte</code>。</p> 
     * @return OutTraffic <p>出流量，单位：<code>Byte</code>。</p>
     */
    public Long getOutTraffic() {
        return this.OutTraffic;
    }

    /**
     * Set <p>出流量，单位：<code>Byte</code>。</p>
     * @param OutTraffic <p>出流量，单位：<code>Byte</code>。</p>
     */
    public void setOutTraffic(Long OutTraffic) {
        this.OutTraffic = OutTraffic;
    }

    /**
     * Get <p>并发连接数。仅标准型nat支持此参数。</p> 
     * @return ConcurrentConnectionCount <p>并发连接数。仅标准型nat支持此参数。</p>
     */
    public Long getConcurrentConnectionCount() {
        return this.ConcurrentConnectionCount;
    }

    /**
     * Set <p>并发连接数。仅标准型nat支持此参数。</p>
     * @param ConcurrentConnectionCount <p>并发连接数。仅标准型nat支持此参数。</p>
     */
    public void setConcurrentConnectionCount(Long ConcurrentConnectionCount) {
        this.ConcurrentConnectionCount = ConcurrentConnectionCount;
    }

    /**
     * Get <p>新建连接速率。仅标准型nat支持此参数。</p> 
     * @return NewConnectionRate <p>新建连接速率。仅标准型nat支持此参数。</p>
     */
    public Long getNewConnectionRate() {
        return this.NewConnectionRate;
    }

    /**
     * Set <p>新建连接速率。仅标准型nat支持此参数。</p>
     * @param NewConnectionRate <p>新建连接速率。仅标准型nat支持此参数。</p>
     */
    public void setNewConnectionRate(Long NewConnectionRate) {
        this.NewConnectionRate = NewConnectionRate;
    }

    /**
     * Get <p>入方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示入方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p> 
     * @return InBandwidthLimit <p>入方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示入方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
     */
    public Float getInBandwidthLimit() {
        return this.InBandwidthLimit;
    }

    /**
     * Set <p>入方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示入方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
     * @param InBandwidthLimit <p>入方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示入方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
     */
    public void setInBandwidthLimit(Float InBandwidthLimit) {
        this.InBandwidthLimit = InBandwidthLimit;
    }

    /**
     * Get <p>出方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示出方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p> 
     * @return OutBandwidthLimit <p>出方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示出方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
     */
    public Float getOutBandwidthLimit() {
        return this.OutBandwidthLimit;
    }

    /**
     * Set <p>出方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示出方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
     * @param OutBandwidthLimit <p>出方向带宽限速值。当值为 -1 时，表示未限速；当值大于等于 0 时，表示出方向带宽限速上限。</p><p>单位：Mbps</p><p>默认值：-1</p>
     */
    public void setOutBandwidthLimit(Float OutBandwidthLimit) {
        this.OutBandwidthLimit = OutBandwidthLimit;
    }

    public NatGatewayFlowMonitorDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NatGatewayFlowMonitorDetail(NatGatewayFlowMonitorDetail source) {
        if (source.PrivateIpAddress != null) {
            this.PrivateIpAddress = new String(source.PrivateIpAddress);
        }
        if (source.InPkg != null) {
            this.InPkg = new Long(source.InPkg);
        }
        if (source.OutPkg != null) {
            this.OutPkg = new Long(source.OutPkg);
        }
        if (source.InTraffic != null) {
            this.InTraffic = new Long(source.InTraffic);
        }
        if (source.OutTraffic != null) {
            this.OutTraffic = new Long(source.OutTraffic);
        }
        if (source.ConcurrentConnectionCount != null) {
            this.ConcurrentConnectionCount = new Long(source.ConcurrentConnectionCount);
        }
        if (source.NewConnectionRate != null) {
            this.NewConnectionRate = new Long(source.NewConnectionRate);
        }
        if (source.InBandwidthLimit != null) {
            this.InBandwidthLimit = new Float(source.InBandwidthLimit);
        }
        if (source.OutBandwidthLimit != null) {
            this.OutBandwidthLimit = new Float(source.OutBandwidthLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrivateIpAddress", this.PrivateIpAddress);
        this.setParamSimple(map, prefix + "InPkg", this.InPkg);
        this.setParamSimple(map, prefix + "OutPkg", this.OutPkg);
        this.setParamSimple(map, prefix + "InTraffic", this.InTraffic);
        this.setParamSimple(map, prefix + "OutTraffic", this.OutTraffic);
        this.setParamSimple(map, prefix + "ConcurrentConnectionCount", this.ConcurrentConnectionCount);
        this.setParamSimple(map, prefix + "NewConnectionRate", this.NewConnectionRate);
        this.setParamSimple(map, prefix + "InBandwidthLimit", this.InBandwidthLimit);
        this.setParamSimple(map, prefix + "OutBandwidthLimit", this.OutBandwidthLimit);

    }
}

