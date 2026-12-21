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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateOutputInfo extends AbstractModel {

    /**
    * <p>输出的名称。</p>
    */
    @SerializedName("OutputName")
    @Expose
    private String OutputName;

    /**
    * <p>输出描述。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>输出的转推协议，支持SRT|RTP|RTMP|RTMP_PULL|RTSP_PULL|RIST。</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>输出地区。</p>
    */
    @SerializedName("OutputRegion")
    @Expose
    private String OutputRegion;

    /**
    * <p>输出类型：Internet/TencentCSS</p>
    */
    @SerializedName("OutputType")
    @Expose
    private String OutputType;

    /**
    * <p>输出模块类型，包括Pinpoint（单点输出，最多支持四路并发输出）；MultiMesh（多路输出，支持大于四路的并发输出，目前可以达到200路）。默认类型为 Pinpoint 输出。对于单个 Flow 一个区域最多只能有一个 MultiMesh 输出</p>
    */
    @SerializedName("OutputKind")
    @Expose
    private String OutputKind;

    /**
    * <p>输出的SRT的配置。</p>
    */
    @SerializedName("SRTSettings")
    @Expose
    private CreateOutputSRTSettings SRTSettings;

    /**
    * <p>输出的RTMP的配置。</p>
    */
    @SerializedName("RTMPSettings")
    @Expose
    private CreateOutputRTMPSettings RTMPSettings;

    /**
    * <p>输出的RTP的配置。</p>
    */
    @SerializedName("RTPSettings")
    @Expose
    private CreateOutputInfoRTPSettings RTPSettings;

    /**
    * <p>IP白名单列表，格式为CIDR，如0.0.0.0/0。<br>当Protocol为RTMP_PULL有效，为空代表不限制客户端IP。</p>
    */
    @SerializedName("AllowIpList")
    @Expose
    private String [] AllowIpList;

    /**
    * <p>最大拉流并发数，最大4，默认4。</p>
    */
    @SerializedName("MaxConcurrent")
    @Expose
    private Long MaxConcurrent;

    /**
    * <p>绑定的输入安全组 ID。</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>可用区，output最多只支持输入一个可用区。</p>
    */
    @SerializedName("Zones")
    @Expose
    private String [] Zones;

    /**
    * <p>输出的RIST的配置。</p>
    */
    @SerializedName("RISTSettings")
    @Expose
    private CreateOutputRistSettings RISTSettings;

    /**
    * <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
    */
    @SerializedName("PidSelector")
    @Expose
    private PidSelector PidSelector;

    /**
    * <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
    */
    @SerializedName("StreamSelector")
    @Expose
    private StreamSelector StreamSelector;

    /**
    * <p>描述当前输出是禁用状态还是启用状态</p><p>枚举值：</p><ul><li>ENABLED： 启用</li><li>DISABLED： 禁用</li></ul><p>默认值：ENABLED</p>
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
     * Get <p>输出的名称。</p> 
     * @return OutputName <p>输出的名称。</p>
     */
    public String getOutputName() {
        return this.OutputName;
    }

    /**
     * Set <p>输出的名称。</p>
     * @param OutputName <p>输出的名称。</p>
     */
    public void setOutputName(String OutputName) {
        this.OutputName = OutputName;
    }

    /**
     * Get <p>输出描述。</p> 
     * @return Description <p>输出描述。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>输出描述。</p>
     * @param Description <p>输出描述。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>输出的转推协议，支持SRT|RTP|RTMP|RTMP_PULL|RTSP_PULL|RIST。</p> 
     * @return Protocol <p>输出的转推协议，支持SRT|RTP|RTMP|RTMP_PULL|RTSP_PULL|RIST。</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>输出的转推协议，支持SRT|RTP|RTMP|RTMP_PULL|RTSP_PULL|RIST。</p>
     * @param Protocol <p>输出的转推协议，支持SRT|RTP|RTMP|RTMP_PULL|RTSP_PULL|RIST。</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>输出地区。</p> 
     * @return OutputRegion <p>输出地区。</p>
     */
    public String getOutputRegion() {
        return this.OutputRegion;
    }

    /**
     * Set <p>输出地区。</p>
     * @param OutputRegion <p>输出地区。</p>
     */
    public void setOutputRegion(String OutputRegion) {
        this.OutputRegion = OutputRegion;
    }

    /**
     * Get <p>输出类型：Internet/TencentCSS</p> 
     * @return OutputType <p>输出类型：Internet/TencentCSS</p>
     */
    public String getOutputType() {
        return this.OutputType;
    }

    /**
     * Set <p>输出类型：Internet/TencentCSS</p>
     * @param OutputType <p>输出类型：Internet/TencentCSS</p>
     */
    public void setOutputType(String OutputType) {
        this.OutputType = OutputType;
    }

    /**
     * Get <p>输出模块类型，包括Pinpoint（单点输出，最多支持四路并发输出）；MultiMesh（多路输出，支持大于四路的并发输出，目前可以达到200路）。默认类型为 Pinpoint 输出。对于单个 Flow 一个区域最多只能有一个 MultiMesh 输出</p> 
     * @return OutputKind <p>输出模块类型，包括Pinpoint（单点输出，最多支持四路并发输出）；MultiMesh（多路输出，支持大于四路的并发输出，目前可以达到200路）。默认类型为 Pinpoint 输出。对于单个 Flow 一个区域最多只能有一个 MultiMesh 输出</p>
     */
    public String getOutputKind() {
        return this.OutputKind;
    }

    /**
     * Set <p>输出模块类型，包括Pinpoint（单点输出，最多支持四路并发输出）；MultiMesh（多路输出，支持大于四路的并发输出，目前可以达到200路）。默认类型为 Pinpoint 输出。对于单个 Flow 一个区域最多只能有一个 MultiMesh 输出</p>
     * @param OutputKind <p>输出模块类型，包括Pinpoint（单点输出，最多支持四路并发输出）；MultiMesh（多路输出，支持大于四路的并发输出，目前可以达到200路）。默认类型为 Pinpoint 输出。对于单个 Flow 一个区域最多只能有一个 MultiMesh 输出</p>
     */
    public void setOutputKind(String OutputKind) {
        this.OutputKind = OutputKind;
    }

    /**
     * Get <p>输出的SRT的配置。</p> 
     * @return SRTSettings <p>输出的SRT的配置。</p>
     */
    public CreateOutputSRTSettings getSRTSettings() {
        return this.SRTSettings;
    }

    /**
     * Set <p>输出的SRT的配置。</p>
     * @param SRTSettings <p>输出的SRT的配置。</p>
     */
    public void setSRTSettings(CreateOutputSRTSettings SRTSettings) {
        this.SRTSettings = SRTSettings;
    }

    /**
     * Get <p>输出的RTMP的配置。</p> 
     * @return RTMPSettings <p>输出的RTMP的配置。</p>
     */
    public CreateOutputRTMPSettings getRTMPSettings() {
        return this.RTMPSettings;
    }

    /**
     * Set <p>输出的RTMP的配置。</p>
     * @param RTMPSettings <p>输出的RTMP的配置。</p>
     */
    public void setRTMPSettings(CreateOutputRTMPSettings RTMPSettings) {
        this.RTMPSettings = RTMPSettings;
    }

    /**
     * Get <p>输出的RTP的配置。</p> 
     * @return RTPSettings <p>输出的RTP的配置。</p>
     */
    public CreateOutputInfoRTPSettings getRTPSettings() {
        return this.RTPSettings;
    }

    /**
     * Set <p>输出的RTP的配置。</p>
     * @param RTPSettings <p>输出的RTP的配置。</p>
     */
    public void setRTPSettings(CreateOutputInfoRTPSettings RTPSettings) {
        this.RTPSettings = RTPSettings;
    }

    /**
     * Get <p>IP白名单列表，格式为CIDR，如0.0.0.0/0。<br>当Protocol为RTMP_PULL有效，为空代表不限制客户端IP。</p> 
     * @return AllowIpList <p>IP白名单列表，格式为CIDR，如0.0.0.0/0。<br>当Protocol为RTMP_PULL有效，为空代表不限制客户端IP。</p>
     */
    public String [] getAllowIpList() {
        return this.AllowIpList;
    }

    /**
     * Set <p>IP白名单列表，格式为CIDR，如0.0.0.0/0。<br>当Protocol为RTMP_PULL有效，为空代表不限制客户端IP。</p>
     * @param AllowIpList <p>IP白名单列表，格式为CIDR，如0.0.0.0/0。<br>当Protocol为RTMP_PULL有效，为空代表不限制客户端IP。</p>
     */
    public void setAllowIpList(String [] AllowIpList) {
        this.AllowIpList = AllowIpList;
    }

    /**
     * Get <p>最大拉流并发数，最大4，默认4。</p> 
     * @return MaxConcurrent <p>最大拉流并发数，最大4，默认4。</p>
     */
    public Long getMaxConcurrent() {
        return this.MaxConcurrent;
    }

    /**
     * Set <p>最大拉流并发数，最大4，默认4。</p>
     * @param MaxConcurrent <p>最大拉流并发数，最大4，默认4。</p>
     */
    public void setMaxConcurrent(Long MaxConcurrent) {
        this.MaxConcurrent = MaxConcurrent;
    }

    /**
     * Get <p>绑定的输入安全组 ID。</p> 
     * @return SecurityGroupIds <p>绑定的输入安全组 ID。</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>绑定的输入安全组 ID。</p>
     * @param SecurityGroupIds <p>绑定的输入安全组 ID。</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    /**
     * Get <p>可用区，output最多只支持输入一个可用区。</p> 
     * @return Zones <p>可用区，output最多只支持输入一个可用区。</p>
     */
    public String [] getZones() {
        return this.Zones;
    }

    /**
     * Set <p>可用区，output最多只支持输入一个可用区。</p>
     * @param Zones <p>可用区，output最多只支持输入一个可用区。</p>
     */
    public void setZones(String [] Zones) {
        this.Zones = Zones;
    }

    /**
     * Get <p>输出的RIST的配置。</p> 
     * @return RISTSettings <p>输出的RIST的配置。</p>
     */
    public CreateOutputRistSettings getRISTSettings() {
        return this.RISTSettings;
    }

    /**
     * Set <p>输出的RIST的配置。</p>
     * @param RISTSettings <p>输出的RIST的配置。</p>
     */
    public void setRISTSettings(CreateOutputRistSettings RISTSettings) {
        this.RISTSettings = RISTSettings;
    }

    /**
     * Get <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p> 
     * @return PidSelector <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
     * @deprecated
     */
    @Deprecated
    public PidSelector getPidSelector() {
        return this.PidSelector;
    }

    /**
     * Set <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
     * @param PidSelector <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
     * @deprecated
     */
    @Deprecated
    public void setPidSelector(PidSelector PidSelector) {
        this.PidSelector = PidSelector;
    }

    /**
     * Get <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p> 
     * @return StreamSelector <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
     */
    public StreamSelector getStreamSelector() {
        return this.StreamSelector;
    }

    /**
     * Set <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
     * @param StreamSelector <p>对于含有多个音/视频轨的流，可以指定需要使用的轨道。PidSelector 与 TrackSelector 只能存在一个</p>
     */
    public void setStreamSelector(StreamSelector StreamSelector) {
        this.StreamSelector = StreamSelector;
    }

    /**
     * Get <p>描述当前输出是禁用状态还是启用状态</p><p>枚举值：</p><ul><li>ENABLED： 启用</li><li>DISABLED： 禁用</li></ul><p>默认值：ENABLED</p> 
     * @return State <p>描述当前输出是禁用状态还是启用状态</p><p>枚举值：</p><ul><li>ENABLED： 启用</li><li>DISABLED： 禁用</li></ul><p>默认值：ENABLED</p>
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set <p>描述当前输出是禁用状态还是启用状态</p><p>枚举值：</p><ul><li>ENABLED： 启用</li><li>DISABLED： 禁用</li></ul><p>默认值：ENABLED</p>
     * @param State <p>描述当前输出是禁用状态还是启用状态</p><p>枚举值：</p><ul><li>ENABLED： 启用</li><li>DISABLED： 禁用</li></ul><p>默认值：ENABLED</p>
     */
    public void setState(String State) {
        this.State = State;
    }

    public CreateOutputInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateOutputInfo(CreateOutputInfo source) {
        if (source.OutputName != null) {
            this.OutputName = new String(source.OutputName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.OutputRegion != null) {
            this.OutputRegion = new String(source.OutputRegion);
        }
        if (source.OutputType != null) {
            this.OutputType = new String(source.OutputType);
        }
        if (source.OutputKind != null) {
            this.OutputKind = new String(source.OutputKind);
        }
        if (source.SRTSettings != null) {
            this.SRTSettings = new CreateOutputSRTSettings(source.SRTSettings);
        }
        if (source.RTMPSettings != null) {
            this.RTMPSettings = new CreateOutputRTMPSettings(source.RTMPSettings);
        }
        if (source.RTPSettings != null) {
            this.RTPSettings = new CreateOutputInfoRTPSettings(source.RTPSettings);
        }
        if (source.AllowIpList != null) {
            this.AllowIpList = new String[source.AllowIpList.length];
            for (int i = 0; i < source.AllowIpList.length; i++) {
                this.AllowIpList[i] = new String(source.AllowIpList[i]);
            }
        }
        if (source.MaxConcurrent != null) {
            this.MaxConcurrent = new Long(source.MaxConcurrent);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.Zones != null) {
            this.Zones = new String[source.Zones.length];
            for (int i = 0; i < source.Zones.length; i++) {
                this.Zones[i] = new String(source.Zones[i]);
            }
        }
        if (source.RISTSettings != null) {
            this.RISTSettings = new CreateOutputRistSettings(source.RISTSettings);
        }
        if (source.PidSelector != null) {
            this.PidSelector = new PidSelector(source.PidSelector);
        }
        if (source.StreamSelector != null) {
            this.StreamSelector = new StreamSelector(source.StreamSelector);
        }
        if (source.State != null) {
            this.State = new String(source.State);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "OutputName", this.OutputName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "OutputRegion", this.OutputRegion);
        this.setParamSimple(map, prefix + "OutputType", this.OutputType);
        this.setParamSimple(map, prefix + "OutputKind", this.OutputKind);
        this.setParamObj(map, prefix + "SRTSettings.", this.SRTSettings);
        this.setParamObj(map, prefix + "RTMPSettings.", this.RTMPSettings);
        this.setParamObj(map, prefix + "RTPSettings.", this.RTPSettings);
        this.setParamArraySimple(map, prefix + "AllowIpList.", this.AllowIpList);
        this.setParamSimple(map, prefix + "MaxConcurrent", this.MaxConcurrent);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamArraySimple(map, prefix + "Zones.", this.Zones);
        this.setParamObj(map, prefix + "RISTSettings.", this.RISTSettings);
        this.setParamObj(map, prefix + "PidSelector.", this.PidSelector);
        this.setParamObj(map, prefix + "StreamSelector.", this.StreamSelector);
        this.setParamSimple(map, prefix + "State", this.State);

    }
}

