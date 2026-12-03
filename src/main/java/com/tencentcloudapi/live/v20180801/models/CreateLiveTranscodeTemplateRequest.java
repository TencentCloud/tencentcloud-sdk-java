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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateLiveTranscodeTemplateRequest extends AbstractModel {

    /**
    * <p>模板名称，例： 900p 仅支持字母和数字的组合。<br>长度限制：<br>  标准转码：1-10个字符<br>  极速高清转码：3-10个字符</p>
    */
    @SerializedName("TemplateName")
    @Expose
    private String TemplateName;

    /**
    * <p>视频码率。范围：0kbps - 8000kbps。<br>0为保持原始码率。<br>注: 转码模板有码率唯一要求，最终保存的码率可能与输入码率有所差别。</p>
    */
    @SerializedName("VideoBitrate")
    @Expose
    private Long VideoBitrate;

    /**
    * <p>音频编码。默认为自动适配</p>
    */
    @SerializedName("Acodec")
    @Expose
    private String Acodec;

    /**
    * <p>音频码率，默认0。<br>范围：0-500。</p>
    */
    @SerializedName("AudioBitrate")
    @Expose
    private Long AudioBitrate;

    /**
    * <p>视频编码：h264/h265/origin，默认origin。</p><p>origin: 保持原始编码格式</p>
    */
    @SerializedName("Vcodec")
    @Expose
    private String Vcodec;

    /**
    * <p>模板描述。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>是否保留视频，0：否，1：是。默认1。</p>
    */
    @SerializedName("NeedVideo")
    @Expose
    private Long NeedVideo;

    /**
    * <p>宽，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始宽度</p>
    */
    @SerializedName("Width")
    @Expose
    private Long Width;

    /**
    * <p>是否保留音频，0：否，1：是。默认1。</p>
    */
    @SerializedName("NeedAudio")
    @Expose
    private Long NeedAudio;

    /**
    * <p>高，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始高度。<br>极速高清模板（AiTransCode = 1 的时候）必须传。</p>
    */
    @SerializedName("Height")
    @Expose
    private Long Height;

    /**
    * <p>帧率，默认0。<br>范围0-60fps</p>
    */
    @SerializedName("Fps")
    @Expose
    private Long Fps;

    /**
    * <p>关键帧间隔，单位：秒。<br>默认原始的间隔<br>范围1-6</p>
    */
    @SerializedName("Gop")
    @Expose
    private Long Gop;

    /**
    * <p>旋转角度，默认0。<br>可取值：0，90，180，270</p>
    */
    @SerializedName("Rotate")
    @Expose
    private Long Rotate;

    /**
    * <p>编码质量：<br>baseline/main/high。默认baseline</p>
    */
    @SerializedName("Profile")
    @Expose
    private String Profile;

    /**
    * <p>当设置的码率&gt;原始码率时，是否以原始码率为准。<br>0：否， 1：是<br>默认 0。</p>
    */
    @SerializedName("BitrateToOrig")
    @Expose
    private Long BitrateToOrig;

    /**
    * <p>当设置的高度&gt;原始高度时，是否以原始高度为准。<br>0：否， 1：是<br>默认 0。</p>
    */
    @SerializedName("HeightToOrig")
    @Expose
    private Long HeightToOrig;

    /**
    * <p>当设置的帧率&gt;原始帧率时，是否以原始帧率为准。<br>0：否， 1：是<br>默认 0。</p>
    */
    @SerializedName("FpsToOrig")
    @Expose
    private Long FpsToOrig;

    /**
    * <p>是否是极速高清模板，0：否，1：是。默认0。</p>
    */
    @SerializedName("AiTransCode")
    @Expose
    private Long AiTransCode;

    /**
    * <p>极速高清视频码率压缩比。<br>极速高清目标码率=VideoBitrate * (1-AdaptBitratePercent)</p><p>取值范围：0.0 到 0.5<br>智能降码：0.5 到 0.9。</p>
    */
    @SerializedName("AdaptBitratePercent")
    @Expose
    private Float AdaptBitratePercent;

    /**
    * <p>是否以短边作为高度，0：否，1：是。默认0。</p>
    */
    @SerializedName("ShortEdgeAsHeight")
    @Expose
    private Long ShortEdgeAsHeight;

    /**
    * <p>DRM 加密类型，可选值：fairplay、normalaes、widevine。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
    */
    @SerializedName("DRMType")
    @Expose
    private String DRMType;

    /**
    * <p>DRM 加密项，可选值：AUDIO、SD、HD、UHD1、UHD2，后四个为一组，同组中的内容只能选一个。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
    */
    @SerializedName("DRMTracks")
    @Expose
    private String DRMTracks;

    /**
    * <p>是否创建自适应码率，默认值 0。<br>0：否。<br>1：是。</p>
    */
    @SerializedName("IsAdaptiveBitRate")
    @Expose
    private Long IsAdaptiveBitRate;

    /**
    * <p>自适应码率，子转码模板信息，当 IsAdaptiveBitRate 为 1 时有效。</p>
    */
    @SerializedName("AdaptiveChildren")
    @Expose
    private ChildTemplateInfo [] AdaptiveChildren;

    /**
    * <p>HLS 分片类型。<br>可选值：ts、fmp4、空字符串。<br>注：编码方式为 H.265 时生效；非 H.265 时可将该字段设置为空字符串。</p>
    */
    @SerializedName("HlsContainerFormat")
    @Expose
    private String HlsContainerFormat;

    /**
    * <p>编码标签。<br>可选值：hvc1、hev1、空字符串。<br>注：HLS 分片类型选择 fmp4 时生效；非 fmp4 时可将该字段设置为空字符串。</p>
    */
    @SerializedName("HlsMp4VideoCodecTag")
    @Expose
    private String HlsMp4VideoCodecTag;

    /**
    * <p>人脸模糊功能。<br>0 或不传：关闭。<br>1：开启。</p>
    */
    @SerializedName("OpenFaceBlur")
    @Expose
    private Long OpenFaceBlur;

    /**
    * <p>响度。</p>
    */
    @SerializedName("Loudness")
    @Expose
    private Float Loudness;

    /**
    * <p>直播字幕模板 Id 。</p>
    */
    @SerializedName("SubtitleTemplateId")
    @Expose
    private Long SubtitleTemplateId;

    /**
    * <p>是否智能降码，1 表示智能降码。如果设置了智能降码，AiTransCode  = 1、Height = 0、VideoBitrate = 0、AdaptBitratePercent、AudienceThreshold 必须传递。</p>
    */
    @SerializedName("AudienceDrivenTranscode")
    @Expose
    private Long AudienceDrivenTranscode;

    /**
    * <p>智能降码人数阈值，当 AudienceDrivenTranscode = 1 时需要传递。</p><p>取值范围：[100, 1000000]</p>
    */
    @SerializedName("AudienceThreshold")
    @Expose
    private Long AudienceThreshold;

    /**
    * <p>音频采样率，控制音频采样频率</p><p>单位：Hz</p><p>仅支持枚举值 44100、48000，0表示不配置该项</p>
    */
    @SerializedName("AudioSampleRate")
    @Expose
    private Long AudioSampleRate;

    /**
    * <p>音频声道数</p><p>单位：路</p><p>1=单声道，2=双声道</p>
    */
    @SerializedName("AudioChannels")
    @Expose
    private Long AudioChannels;

    /**
    * <p>是否透传 SEI 信息    </p><p>0=否，1=是</p>
    */
    @SerializedName("PassthroughSEI")
    @Expose
    private Long PassthroughSEI;

    /**
    * <p>无人观看时停止时长阈值</p><p>单位：秒</p><p>取之范围为15 ~ 86400，0表示不配置该项；只支持普通转码跟极速高清模版  自适应码率模版不支持转码停止时长。</p>
    */
    @SerializedName("IdleStopTime")
    @Expose
    private Long IdleStopTime;

    /**
    * <p>视频码率上限</p><p>取值范围：[101, 2000]</p><p>单位：kbps</p>
    */
    @SerializedName("MaxVideoBitrate")
    @Expose
    private Long MaxVideoBitrate;

    /**
     * Get <p>模板名称，例： 900p 仅支持字母和数字的组合。<br>长度限制：<br>  标准转码：1-10个字符<br>  极速高清转码：3-10个字符</p> 
     * @return TemplateName <p>模板名称，例： 900p 仅支持字母和数字的组合。<br>长度限制：<br>  标准转码：1-10个字符<br>  极速高清转码：3-10个字符</p>
     */
    public String getTemplateName() {
        return this.TemplateName;
    }

    /**
     * Set <p>模板名称，例： 900p 仅支持字母和数字的组合。<br>长度限制：<br>  标准转码：1-10个字符<br>  极速高清转码：3-10个字符</p>
     * @param TemplateName <p>模板名称，例： 900p 仅支持字母和数字的组合。<br>长度限制：<br>  标准转码：1-10个字符<br>  极速高清转码：3-10个字符</p>
     */
    public void setTemplateName(String TemplateName) {
        this.TemplateName = TemplateName;
    }

    /**
     * Get <p>视频码率。范围：0kbps - 8000kbps。<br>0为保持原始码率。<br>注: 转码模板有码率唯一要求，最终保存的码率可能与输入码率有所差别。</p> 
     * @return VideoBitrate <p>视频码率。范围：0kbps - 8000kbps。<br>0为保持原始码率。<br>注: 转码模板有码率唯一要求，最终保存的码率可能与输入码率有所差别。</p>
     */
    public Long getVideoBitrate() {
        return this.VideoBitrate;
    }

    /**
     * Set <p>视频码率。范围：0kbps - 8000kbps。<br>0为保持原始码率。<br>注: 转码模板有码率唯一要求，最终保存的码率可能与输入码率有所差别。</p>
     * @param VideoBitrate <p>视频码率。范围：0kbps - 8000kbps。<br>0为保持原始码率。<br>注: 转码模板有码率唯一要求，最终保存的码率可能与输入码率有所差别。</p>
     */
    public void setVideoBitrate(Long VideoBitrate) {
        this.VideoBitrate = VideoBitrate;
    }

    /**
     * Get <p>音频编码。默认为自动适配</p> 
     * @return Acodec <p>音频编码。默认为自动适配</p>
     */
    public String getAcodec() {
        return this.Acodec;
    }

    /**
     * Set <p>音频编码。默认为自动适配</p>
     * @param Acodec <p>音频编码。默认为自动适配</p>
     */
    public void setAcodec(String Acodec) {
        this.Acodec = Acodec;
    }

    /**
     * Get <p>音频码率，默认0。<br>范围：0-500。</p> 
     * @return AudioBitrate <p>音频码率，默认0。<br>范围：0-500。</p>
     */
    public Long getAudioBitrate() {
        return this.AudioBitrate;
    }

    /**
     * Set <p>音频码率，默认0。<br>范围：0-500。</p>
     * @param AudioBitrate <p>音频码率，默认0。<br>范围：0-500。</p>
     */
    public void setAudioBitrate(Long AudioBitrate) {
        this.AudioBitrate = AudioBitrate;
    }

    /**
     * Get <p>视频编码：h264/h265/origin，默认origin。</p><p>origin: 保持原始编码格式</p> 
     * @return Vcodec <p>视频编码：h264/h265/origin，默认origin。</p><p>origin: 保持原始编码格式</p>
     */
    public String getVcodec() {
        return this.Vcodec;
    }

    /**
     * Set <p>视频编码：h264/h265/origin，默认origin。</p><p>origin: 保持原始编码格式</p>
     * @param Vcodec <p>视频编码：h264/h265/origin，默认origin。</p><p>origin: 保持原始编码格式</p>
     */
    public void setVcodec(String Vcodec) {
        this.Vcodec = Vcodec;
    }

    /**
     * Get <p>模板描述。</p> 
     * @return Description <p>模板描述。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>模板描述。</p>
     * @param Description <p>模板描述。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>是否保留视频，0：否，1：是。默认1。</p> 
     * @return NeedVideo <p>是否保留视频，0：否，1：是。默认1。</p>
     */
    public Long getNeedVideo() {
        return this.NeedVideo;
    }

    /**
     * Set <p>是否保留视频，0：否，1：是。默认1。</p>
     * @param NeedVideo <p>是否保留视频，0：否，1：是。默认1。</p>
     */
    public void setNeedVideo(Long NeedVideo) {
        this.NeedVideo = NeedVideo;
    }

    /**
     * Get <p>宽，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始宽度</p> 
     * @return Width <p>宽，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始宽度</p>
     */
    public Long getWidth() {
        return this.Width;
    }

    /**
     * Set <p>宽，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始宽度</p>
     * @param Width <p>宽，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始宽度</p>
     */
    public void setWidth(Long Width) {
        this.Width = Width;
    }

    /**
     * Get <p>是否保留音频，0：否，1：是。默认1。</p> 
     * @return NeedAudio <p>是否保留音频，0：否，1：是。默认1。</p>
     */
    public Long getNeedAudio() {
        return this.NeedAudio;
    }

    /**
     * Set <p>是否保留音频，0：否，1：是。默认1。</p>
     * @param NeedAudio <p>是否保留音频，0：否，1：是。默认1。</p>
     */
    public void setNeedAudio(Long NeedAudio) {
        this.NeedAudio = NeedAudio;
    }

    /**
     * Get <p>高，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始高度。<br>极速高清模板（AiTransCode = 1 的时候）必须传。</p> 
     * @return Height <p>高，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始高度。<br>极速高清模板（AiTransCode = 1 的时候）必须传。</p>
     */
    public Long getHeight() {
        return this.Height;
    }

    /**
     * Set <p>高，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始高度。<br>极速高清模板（AiTransCode = 1 的时候）必须传。</p>
     * @param Height <p>高，默认0。<br>范围[0-3000]<br>数值必须是2的倍数，0是原始高度。<br>极速高清模板（AiTransCode = 1 的时候）必须传。</p>
     */
    public void setHeight(Long Height) {
        this.Height = Height;
    }

    /**
     * Get <p>帧率，默认0。<br>范围0-60fps</p> 
     * @return Fps <p>帧率，默认0。<br>范围0-60fps</p>
     */
    public Long getFps() {
        return this.Fps;
    }

    /**
     * Set <p>帧率，默认0。<br>范围0-60fps</p>
     * @param Fps <p>帧率，默认0。<br>范围0-60fps</p>
     */
    public void setFps(Long Fps) {
        this.Fps = Fps;
    }

    /**
     * Get <p>关键帧间隔，单位：秒。<br>默认原始的间隔<br>范围1-6</p> 
     * @return Gop <p>关键帧间隔，单位：秒。<br>默认原始的间隔<br>范围1-6</p>
     */
    public Long getGop() {
        return this.Gop;
    }

    /**
     * Set <p>关键帧间隔，单位：秒。<br>默认原始的间隔<br>范围1-6</p>
     * @param Gop <p>关键帧间隔，单位：秒。<br>默认原始的间隔<br>范围1-6</p>
     */
    public void setGop(Long Gop) {
        this.Gop = Gop;
    }

    /**
     * Get <p>旋转角度，默认0。<br>可取值：0，90，180，270</p> 
     * @return Rotate <p>旋转角度，默认0。<br>可取值：0，90，180，270</p>
     */
    public Long getRotate() {
        return this.Rotate;
    }

    /**
     * Set <p>旋转角度，默认0。<br>可取值：0，90，180，270</p>
     * @param Rotate <p>旋转角度，默认0。<br>可取值：0，90，180，270</p>
     */
    public void setRotate(Long Rotate) {
        this.Rotate = Rotate;
    }

    /**
     * Get <p>编码质量：<br>baseline/main/high。默认baseline</p> 
     * @return Profile <p>编码质量：<br>baseline/main/high。默认baseline</p>
     */
    public String getProfile() {
        return this.Profile;
    }

    /**
     * Set <p>编码质量：<br>baseline/main/high。默认baseline</p>
     * @param Profile <p>编码质量：<br>baseline/main/high。默认baseline</p>
     */
    public void setProfile(String Profile) {
        this.Profile = Profile;
    }

    /**
     * Get <p>当设置的码率&gt;原始码率时，是否以原始码率为准。<br>0：否， 1：是<br>默认 0。</p> 
     * @return BitrateToOrig <p>当设置的码率&gt;原始码率时，是否以原始码率为准。<br>0：否， 1：是<br>默认 0。</p>
     */
    public Long getBitrateToOrig() {
        return this.BitrateToOrig;
    }

    /**
     * Set <p>当设置的码率&gt;原始码率时，是否以原始码率为准。<br>0：否， 1：是<br>默认 0。</p>
     * @param BitrateToOrig <p>当设置的码率&gt;原始码率时，是否以原始码率为准。<br>0：否， 1：是<br>默认 0。</p>
     */
    public void setBitrateToOrig(Long BitrateToOrig) {
        this.BitrateToOrig = BitrateToOrig;
    }

    /**
     * Get <p>当设置的高度&gt;原始高度时，是否以原始高度为准。<br>0：否， 1：是<br>默认 0。</p> 
     * @return HeightToOrig <p>当设置的高度&gt;原始高度时，是否以原始高度为准。<br>0：否， 1：是<br>默认 0。</p>
     */
    public Long getHeightToOrig() {
        return this.HeightToOrig;
    }

    /**
     * Set <p>当设置的高度&gt;原始高度时，是否以原始高度为准。<br>0：否， 1：是<br>默认 0。</p>
     * @param HeightToOrig <p>当设置的高度&gt;原始高度时，是否以原始高度为准。<br>0：否， 1：是<br>默认 0。</p>
     */
    public void setHeightToOrig(Long HeightToOrig) {
        this.HeightToOrig = HeightToOrig;
    }

    /**
     * Get <p>当设置的帧率&gt;原始帧率时，是否以原始帧率为准。<br>0：否， 1：是<br>默认 0。</p> 
     * @return FpsToOrig <p>当设置的帧率&gt;原始帧率时，是否以原始帧率为准。<br>0：否， 1：是<br>默认 0。</p>
     */
    public Long getFpsToOrig() {
        return this.FpsToOrig;
    }

    /**
     * Set <p>当设置的帧率&gt;原始帧率时，是否以原始帧率为准。<br>0：否， 1：是<br>默认 0。</p>
     * @param FpsToOrig <p>当设置的帧率&gt;原始帧率时，是否以原始帧率为准。<br>0：否， 1：是<br>默认 0。</p>
     */
    public void setFpsToOrig(Long FpsToOrig) {
        this.FpsToOrig = FpsToOrig;
    }

    /**
     * Get <p>是否是极速高清模板，0：否，1：是。默认0。</p> 
     * @return AiTransCode <p>是否是极速高清模板，0：否，1：是。默认0。</p>
     */
    public Long getAiTransCode() {
        return this.AiTransCode;
    }

    /**
     * Set <p>是否是极速高清模板，0：否，1：是。默认0。</p>
     * @param AiTransCode <p>是否是极速高清模板，0：否，1：是。默认0。</p>
     */
    public void setAiTransCode(Long AiTransCode) {
        this.AiTransCode = AiTransCode;
    }

    /**
     * Get <p>极速高清视频码率压缩比。<br>极速高清目标码率=VideoBitrate * (1-AdaptBitratePercent)</p><p>取值范围：0.0 到 0.5<br>智能降码：0.5 到 0.9。</p> 
     * @return AdaptBitratePercent <p>极速高清视频码率压缩比。<br>极速高清目标码率=VideoBitrate * (1-AdaptBitratePercent)</p><p>取值范围：0.0 到 0.5<br>智能降码：0.5 到 0.9。</p>
     */
    public Float getAdaptBitratePercent() {
        return this.AdaptBitratePercent;
    }

    /**
     * Set <p>极速高清视频码率压缩比。<br>极速高清目标码率=VideoBitrate * (1-AdaptBitratePercent)</p><p>取值范围：0.0 到 0.5<br>智能降码：0.5 到 0.9。</p>
     * @param AdaptBitratePercent <p>极速高清视频码率压缩比。<br>极速高清目标码率=VideoBitrate * (1-AdaptBitratePercent)</p><p>取值范围：0.0 到 0.5<br>智能降码：0.5 到 0.9。</p>
     */
    public void setAdaptBitratePercent(Float AdaptBitratePercent) {
        this.AdaptBitratePercent = AdaptBitratePercent;
    }

    /**
     * Get <p>是否以短边作为高度，0：否，1：是。默认0。</p> 
     * @return ShortEdgeAsHeight <p>是否以短边作为高度，0：否，1：是。默认0。</p>
     */
    public Long getShortEdgeAsHeight() {
        return this.ShortEdgeAsHeight;
    }

    /**
     * Set <p>是否以短边作为高度，0：否，1：是。默认0。</p>
     * @param ShortEdgeAsHeight <p>是否以短边作为高度，0：否，1：是。默认0。</p>
     */
    public void setShortEdgeAsHeight(Long ShortEdgeAsHeight) {
        this.ShortEdgeAsHeight = ShortEdgeAsHeight;
    }

    /**
     * Get <p>DRM 加密类型，可选值：fairplay、normalaes、widevine。<br>不传递或者为空字符串，清空之前的DRM配置。</p> 
     * @return DRMType <p>DRM 加密类型，可选值：fairplay、normalaes、widevine。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
     */
    public String getDRMType() {
        return this.DRMType;
    }

    /**
     * Set <p>DRM 加密类型，可选值：fairplay、normalaes、widevine。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
     * @param DRMType <p>DRM 加密类型，可选值：fairplay、normalaes、widevine。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
     */
    public void setDRMType(String DRMType) {
        this.DRMType = DRMType;
    }

    /**
     * Get <p>DRM 加密项，可选值：AUDIO、SD、HD、UHD1、UHD2，后四个为一组，同组中的内容只能选一个。<br>不传递或者为空字符串，清空之前的DRM配置。</p> 
     * @return DRMTracks <p>DRM 加密项，可选值：AUDIO、SD、HD、UHD1、UHD2，后四个为一组，同组中的内容只能选一个。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
     */
    public String getDRMTracks() {
        return this.DRMTracks;
    }

    /**
     * Set <p>DRM 加密项，可选值：AUDIO、SD、HD、UHD1、UHD2，后四个为一组，同组中的内容只能选一个。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
     * @param DRMTracks <p>DRM 加密项，可选值：AUDIO、SD、HD、UHD1、UHD2，后四个为一组，同组中的内容只能选一个。<br>不传递或者为空字符串，清空之前的DRM配置。</p>
     */
    public void setDRMTracks(String DRMTracks) {
        this.DRMTracks = DRMTracks;
    }

    /**
     * Get <p>是否创建自适应码率，默认值 0。<br>0：否。<br>1：是。</p> 
     * @return IsAdaptiveBitRate <p>是否创建自适应码率，默认值 0。<br>0：否。<br>1：是。</p>
     */
    public Long getIsAdaptiveBitRate() {
        return this.IsAdaptiveBitRate;
    }

    /**
     * Set <p>是否创建自适应码率，默认值 0。<br>0：否。<br>1：是。</p>
     * @param IsAdaptiveBitRate <p>是否创建自适应码率，默认值 0。<br>0：否。<br>1：是。</p>
     */
    public void setIsAdaptiveBitRate(Long IsAdaptiveBitRate) {
        this.IsAdaptiveBitRate = IsAdaptiveBitRate;
    }

    /**
     * Get <p>自适应码率，子转码模板信息，当 IsAdaptiveBitRate 为 1 时有效。</p> 
     * @return AdaptiveChildren <p>自适应码率，子转码模板信息，当 IsAdaptiveBitRate 为 1 时有效。</p>
     */
    public ChildTemplateInfo [] getAdaptiveChildren() {
        return this.AdaptiveChildren;
    }

    /**
     * Set <p>自适应码率，子转码模板信息，当 IsAdaptiveBitRate 为 1 时有效。</p>
     * @param AdaptiveChildren <p>自适应码率，子转码模板信息，当 IsAdaptiveBitRate 为 1 时有效。</p>
     */
    public void setAdaptiveChildren(ChildTemplateInfo [] AdaptiveChildren) {
        this.AdaptiveChildren = AdaptiveChildren;
    }

    /**
     * Get <p>HLS 分片类型。<br>可选值：ts、fmp4、空字符串。<br>注：编码方式为 H.265 时生效；非 H.265 时可将该字段设置为空字符串。</p> 
     * @return HlsContainerFormat <p>HLS 分片类型。<br>可选值：ts、fmp4、空字符串。<br>注：编码方式为 H.265 时生效；非 H.265 时可将该字段设置为空字符串。</p>
     */
    public String getHlsContainerFormat() {
        return this.HlsContainerFormat;
    }

    /**
     * Set <p>HLS 分片类型。<br>可选值：ts、fmp4、空字符串。<br>注：编码方式为 H.265 时生效；非 H.265 时可将该字段设置为空字符串。</p>
     * @param HlsContainerFormat <p>HLS 分片类型。<br>可选值：ts、fmp4、空字符串。<br>注：编码方式为 H.265 时生效；非 H.265 时可将该字段设置为空字符串。</p>
     */
    public void setHlsContainerFormat(String HlsContainerFormat) {
        this.HlsContainerFormat = HlsContainerFormat;
    }

    /**
     * Get <p>编码标签。<br>可选值：hvc1、hev1、空字符串。<br>注：HLS 分片类型选择 fmp4 时生效；非 fmp4 时可将该字段设置为空字符串。</p> 
     * @return HlsMp4VideoCodecTag <p>编码标签。<br>可选值：hvc1、hev1、空字符串。<br>注：HLS 分片类型选择 fmp4 时生效；非 fmp4 时可将该字段设置为空字符串。</p>
     */
    public String getHlsMp4VideoCodecTag() {
        return this.HlsMp4VideoCodecTag;
    }

    /**
     * Set <p>编码标签。<br>可选值：hvc1、hev1、空字符串。<br>注：HLS 分片类型选择 fmp4 时生效；非 fmp4 时可将该字段设置为空字符串。</p>
     * @param HlsMp4VideoCodecTag <p>编码标签。<br>可选值：hvc1、hev1、空字符串。<br>注：HLS 分片类型选择 fmp4 时生效；非 fmp4 时可将该字段设置为空字符串。</p>
     */
    public void setHlsMp4VideoCodecTag(String HlsMp4VideoCodecTag) {
        this.HlsMp4VideoCodecTag = HlsMp4VideoCodecTag;
    }

    /**
     * Get <p>人脸模糊功能。<br>0 或不传：关闭。<br>1：开启。</p> 
     * @return OpenFaceBlur <p>人脸模糊功能。<br>0 或不传：关闭。<br>1：开启。</p>
     */
    public Long getOpenFaceBlur() {
        return this.OpenFaceBlur;
    }

    /**
     * Set <p>人脸模糊功能。<br>0 或不传：关闭。<br>1：开启。</p>
     * @param OpenFaceBlur <p>人脸模糊功能。<br>0 或不传：关闭。<br>1：开启。</p>
     */
    public void setOpenFaceBlur(Long OpenFaceBlur) {
        this.OpenFaceBlur = OpenFaceBlur;
    }

    /**
     * Get <p>响度。</p> 
     * @return Loudness <p>响度。</p>
     */
    public Float getLoudness() {
        return this.Loudness;
    }

    /**
     * Set <p>响度。</p>
     * @param Loudness <p>响度。</p>
     */
    public void setLoudness(Float Loudness) {
        this.Loudness = Loudness;
    }

    /**
     * Get <p>直播字幕模板 Id 。</p> 
     * @return SubtitleTemplateId <p>直播字幕模板 Id 。</p>
     */
    public Long getSubtitleTemplateId() {
        return this.SubtitleTemplateId;
    }

    /**
     * Set <p>直播字幕模板 Id 。</p>
     * @param SubtitleTemplateId <p>直播字幕模板 Id 。</p>
     */
    public void setSubtitleTemplateId(Long SubtitleTemplateId) {
        this.SubtitleTemplateId = SubtitleTemplateId;
    }

    /**
     * Get <p>是否智能降码，1 表示智能降码。如果设置了智能降码，AiTransCode  = 1、Height = 0、VideoBitrate = 0、AdaptBitratePercent、AudienceThreshold 必须传递。</p> 
     * @return AudienceDrivenTranscode <p>是否智能降码，1 表示智能降码。如果设置了智能降码，AiTransCode  = 1、Height = 0、VideoBitrate = 0、AdaptBitratePercent、AudienceThreshold 必须传递。</p>
     */
    public Long getAudienceDrivenTranscode() {
        return this.AudienceDrivenTranscode;
    }

    /**
     * Set <p>是否智能降码，1 表示智能降码。如果设置了智能降码，AiTransCode  = 1、Height = 0、VideoBitrate = 0、AdaptBitratePercent、AudienceThreshold 必须传递。</p>
     * @param AudienceDrivenTranscode <p>是否智能降码，1 表示智能降码。如果设置了智能降码，AiTransCode  = 1、Height = 0、VideoBitrate = 0、AdaptBitratePercent、AudienceThreshold 必须传递。</p>
     */
    public void setAudienceDrivenTranscode(Long AudienceDrivenTranscode) {
        this.AudienceDrivenTranscode = AudienceDrivenTranscode;
    }

    /**
     * Get <p>智能降码人数阈值，当 AudienceDrivenTranscode = 1 时需要传递。</p><p>取值范围：[100, 1000000]</p> 
     * @return AudienceThreshold <p>智能降码人数阈值，当 AudienceDrivenTranscode = 1 时需要传递。</p><p>取值范围：[100, 1000000]</p>
     */
    public Long getAudienceThreshold() {
        return this.AudienceThreshold;
    }

    /**
     * Set <p>智能降码人数阈值，当 AudienceDrivenTranscode = 1 时需要传递。</p><p>取值范围：[100, 1000000]</p>
     * @param AudienceThreshold <p>智能降码人数阈值，当 AudienceDrivenTranscode = 1 时需要传递。</p><p>取值范围：[100, 1000000]</p>
     */
    public void setAudienceThreshold(Long AudienceThreshold) {
        this.AudienceThreshold = AudienceThreshold;
    }

    /**
     * Get <p>音频采样率，控制音频采样频率</p><p>单位：Hz</p><p>仅支持枚举值 44100、48000，0表示不配置该项</p> 
     * @return AudioSampleRate <p>音频采样率，控制音频采样频率</p><p>单位：Hz</p><p>仅支持枚举值 44100、48000，0表示不配置该项</p>
     */
    public Long getAudioSampleRate() {
        return this.AudioSampleRate;
    }

    /**
     * Set <p>音频采样率，控制音频采样频率</p><p>单位：Hz</p><p>仅支持枚举值 44100、48000，0表示不配置该项</p>
     * @param AudioSampleRate <p>音频采样率，控制音频采样频率</p><p>单位：Hz</p><p>仅支持枚举值 44100、48000，0表示不配置该项</p>
     */
    public void setAudioSampleRate(Long AudioSampleRate) {
        this.AudioSampleRate = AudioSampleRate;
    }

    /**
     * Get <p>音频声道数</p><p>单位：路</p><p>1=单声道，2=双声道</p> 
     * @return AudioChannels <p>音频声道数</p><p>单位：路</p><p>1=单声道，2=双声道</p>
     */
    public Long getAudioChannels() {
        return this.AudioChannels;
    }

    /**
     * Set <p>音频声道数</p><p>单位：路</p><p>1=单声道，2=双声道</p>
     * @param AudioChannels <p>音频声道数</p><p>单位：路</p><p>1=单声道，2=双声道</p>
     */
    public void setAudioChannels(Long AudioChannels) {
        this.AudioChannels = AudioChannels;
    }

    /**
     * Get <p>是否透传 SEI 信息    </p><p>0=否，1=是</p> 
     * @return PassthroughSEI <p>是否透传 SEI 信息    </p><p>0=否，1=是</p>
     */
    public Long getPassthroughSEI() {
        return this.PassthroughSEI;
    }

    /**
     * Set <p>是否透传 SEI 信息    </p><p>0=否，1=是</p>
     * @param PassthroughSEI <p>是否透传 SEI 信息    </p><p>0=否，1=是</p>
     */
    public void setPassthroughSEI(Long PassthroughSEI) {
        this.PassthroughSEI = PassthroughSEI;
    }

    /**
     * Get <p>无人观看时停止时长阈值</p><p>单位：秒</p><p>取之范围为15 ~ 86400，0表示不配置该项；只支持普通转码跟极速高清模版  自适应码率模版不支持转码停止时长。</p> 
     * @return IdleStopTime <p>无人观看时停止时长阈值</p><p>单位：秒</p><p>取之范围为15 ~ 86400，0表示不配置该项；只支持普通转码跟极速高清模版  自适应码率模版不支持转码停止时长。</p>
     */
    public Long getIdleStopTime() {
        return this.IdleStopTime;
    }

    /**
     * Set <p>无人观看时停止时长阈值</p><p>单位：秒</p><p>取之范围为15 ~ 86400，0表示不配置该项；只支持普通转码跟极速高清模版  自适应码率模版不支持转码停止时长。</p>
     * @param IdleStopTime <p>无人观看时停止时长阈值</p><p>单位：秒</p><p>取之范围为15 ~ 86400，0表示不配置该项；只支持普通转码跟极速高清模版  自适应码率模版不支持转码停止时长。</p>
     */
    public void setIdleStopTime(Long IdleStopTime) {
        this.IdleStopTime = IdleStopTime;
    }

    /**
     * Get <p>视频码率上限</p><p>取值范围：[101, 2000]</p><p>单位：kbps</p> 
     * @return MaxVideoBitrate <p>视频码率上限</p><p>取值范围：[101, 2000]</p><p>单位：kbps</p>
     */
    public Long getMaxVideoBitrate() {
        return this.MaxVideoBitrate;
    }

    /**
     * Set <p>视频码率上限</p><p>取值范围：[101, 2000]</p><p>单位：kbps</p>
     * @param MaxVideoBitrate <p>视频码率上限</p><p>取值范围：[101, 2000]</p><p>单位：kbps</p>
     */
    public void setMaxVideoBitrate(Long MaxVideoBitrate) {
        this.MaxVideoBitrate = MaxVideoBitrate;
    }

    public CreateLiveTranscodeTemplateRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateLiveTranscodeTemplateRequest(CreateLiveTranscodeTemplateRequest source) {
        if (source.TemplateName != null) {
            this.TemplateName = new String(source.TemplateName);
        }
        if (source.VideoBitrate != null) {
            this.VideoBitrate = new Long(source.VideoBitrate);
        }
        if (source.Acodec != null) {
            this.Acodec = new String(source.Acodec);
        }
        if (source.AudioBitrate != null) {
            this.AudioBitrate = new Long(source.AudioBitrate);
        }
        if (source.Vcodec != null) {
            this.Vcodec = new String(source.Vcodec);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.NeedVideo != null) {
            this.NeedVideo = new Long(source.NeedVideo);
        }
        if (source.Width != null) {
            this.Width = new Long(source.Width);
        }
        if (source.NeedAudio != null) {
            this.NeedAudio = new Long(source.NeedAudio);
        }
        if (source.Height != null) {
            this.Height = new Long(source.Height);
        }
        if (source.Fps != null) {
            this.Fps = new Long(source.Fps);
        }
        if (source.Gop != null) {
            this.Gop = new Long(source.Gop);
        }
        if (source.Rotate != null) {
            this.Rotate = new Long(source.Rotate);
        }
        if (source.Profile != null) {
            this.Profile = new String(source.Profile);
        }
        if (source.BitrateToOrig != null) {
            this.BitrateToOrig = new Long(source.BitrateToOrig);
        }
        if (source.HeightToOrig != null) {
            this.HeightToOrig = new Long(source.HeightToOrig);
        }
        if (source.FpsToOrig != null) {
            this.FpsToOrig = new Long(source.FpsToOrig);
        }
        if (source.AiTransCode != null) {
            this.AiTransCode = new Long(source.AiTransCode);
        }
        if (source.AdaptBitratePercent != null) {
            this.AdaptBitratePercent = new Float(source.AdaptBitratePercent);
        }
        if (source.ShortEdgeAsHeight != null) {
            this.ShortEdgeAsHeight = new Long(source.ShortEdgeAsHeight);
        }
        if (source.DRMType != null) {
            this.DRMType = new String(source.DRMType);
        }
        if (source.DRMTracks != null) {
            this.DRMTracks = new String(source.DRMTracks);
        }
        if (source.IsAdaptiveBitRate != null) {
            this.IsAdaptiveBitRate = new Long(source.IsAdaptiveBitRate);
        }
        if (source.AdaptiveChildren != null) {
            this.AdaptiveChildren = new ChildTemplateInfo[source.AdaptiveChildren.length];
            for (int i = 0; i < source.AdaptiveChildren.length; i++) {
                this.AdaptiveChildren[i] = new ChildTemplateInfo(source.AdaptiveChildren[i]);
            }
        }
        if (source.HlsContainerFormat != null) {
            this.HlsContainerFormat = new String(source.HlsContainerFormat);
        }
        if (source.HlsMp4VideoCodecTag != null) {
            this.HlsMp4VideoCodecTag = new String(source.HlsMp4VideoCodecTag);
        }
        if (source.OpenFaceBlur != null) {
            this.OpenFaceBlur = new Long(source.OpenFaceBlur);
        }
        if (source.Loudness != null) {
            this.Loudness = new Float(source.Loudness);
        }
        if (source.SubtitleTemplateId != null) {
            this.SubtitleTemplateId = new Long(source.SubtitleTemplateId);
        }
        if (source.AudienceDrivenTranscode != null) {
            this.AudienceDrivenTranscode = new Long(source.AudienceDrivenTranscode);
        }
        if (source.AudienceThreshold != null) {
            this.AudienceThreshold = new Long(source.AudienceThreshold);
        }
        if (source.AudioSampleRate != null) {
            this.AudioSampleRate = new Long(source.AudioSampleRate);
        }
        if (source.AudioChannels != null) {
            this.AudioChannels = new Long(source.AudioChannels);
        }
        if (source.PassthroughSEI != null) {
            this.PassthroughSEI = new Long(source.PassthroughSEI);
        }
        if (source.IdleStopTime != null) {
            this.IdleStopTime = new Long(source.IdleStopTime);
        }
        if (source.MaxVideoBitrate != null) {
            this.MaxVideoBitrate = new Long(source.MaxVideoBitrate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateName", this.TemplateName);
        this.setParamSimple(map, prefix + "VideoBitrate", this.VideoBitrate);
        this.setParamSimple(map, prefix + "Acodec", this.Acodec);
        this.setParamSimple(map, prefix + "AudioBitrate", this.AudioBitrate);
        this.setParamSimple(map, prefix + "Vcodec", this.Vcodec);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "NeedVideo", this.NeedVideo);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "NeedAudio", this.NeedAudio);
        this.setParamSimple(map, prefix + "Height", this.Height);
        this.setParamSimple(map, prefix + "Fps", this.Fps);
        this.setParamSimple(map, prefix + "Gop", this.Gop);
        this.setParamSimple(map, prefix + "Rotate", this.Rotate);
        this.setParamSimple(map, prefix + "Profile", this.Profile);
        this.setParamSimple(map, prefix + "BitrateToOrig", this.BitrateToOrig);
        this.setParamSimple(map, prefix + "HeightToOrig", this.HeightToOrig);
        this.setParamSimple(map, prefix + "FpsToOrig", this.FpsToOrig);
        this.setParamSimple(map, prefix + "AiTransCode", this.AiTransCode);
        this.setParamSimple(map, prefix + "AdaptBitratePercent", this.AdaptBitratePercent);
        this.setParamSimple(map, prefix + "ShortEdgeAsHeight", this.ShortEdgeAsHeight);
        this.setParamSimple(map, prefix + "DRMType", this.DRMType);
        this.setParamSimple(map, prefix + "DRMTracks", this.DRMTracks);
        this.setParamSimple(map, prefix + "IsAdaptiveBitRate", this.IsAdaptiveBitRate);
        this.setParamArrayObj(map, prefix + "AdaptiveChildren.", this.AdaptiveChildren);
        this.setParamSimple(map, prefix + "HlsContainerFormat", this.HlsContainerFormat);
        this.setParamSimple(map, prefix + "HlsMp4VideoCodecTag", this.HlsMp4VideoCodecTag);
        this.setParamSimple(map, prefix + "OpenFaceBlur", this.OpenFaceBlur);
        this.setParamSimple(map, prefix + "Loudness", this.Loudness);
        this.setParamSimple(map, prefix + "SubtitleTemplateId", this.SubtitleTemplateId);
        this.setParamSimple(map, prefix + "AudienceDrivenTranscode", this.AudienceDrivenTranscode);
        this.setParamSimple(map, prefix + "AudienceThreshold", this.AudienceThreshold);
        this.setParamSimple(map, prefix + "AudioSampleRate", this.AudioSampleRate);
        this.setParamSimple(map, prefix + "AudioChannels", this.AudioChannels);
        this.setParamSimple(map, prefix + "PassthroughSEI", this.PassthroughSEI);
        this.setParamSimple(map, prefix + "IdleStopTime", this.IdleStopTime);
        this.setParamSimple(map, prefix + "MaxVideoBitrate", this.MaxVideoBitrate);

    }
}

