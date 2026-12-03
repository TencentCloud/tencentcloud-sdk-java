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

public class ComposeMediaItem extends AbstractModel {

    /**
    * <p>元素类型。取值有：</p><li>Video：视频元素。</li><li>Audio：音频元素。</li><li>Image：图片元素。</li><li>Transition：转场元素。</li><li>Subtitle：字幕元素。</li><li>Empty：空白元素。</li>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>视频元素，当 Type = Video 时有效。</p>
    */
    @SerializedName("Video")
    @Expose
    private ComposeVideoItem Video;

    /**
    * <p>音频元素，当 Type = Audio 时有效。</p>
    */
    @SerializedName("Audio")
    @Expose
    private ComposeAudioItem Audio;

    /**
    * <p>图片元素，当 Type = Image 时有效。</p>
    */
    @SerializedName("Image")
    @Expose
    private ComposeImageItem Image;

    /**
    * <p>转场元素，当 Type = Transition 时有效。</p>
    */
    @SerializedName("Transition")
    @Expose
    private ComposeTransitionItem Transition;

    /**
    * <p>字幕元素，当&nbsp;Type = Subtitle 时有效。</p>
    */
    @SerializedName("Subtitle")
    @Expose
    private ComposeSubtitleItem Subtitle;

    /**
    * <p>空白元素，当 Type = Empty 时有效。用于时间轴的占位。</p>
    */
    @SerializedName("Empty")
    @Expose
    private ComposeEmptyItem Empty;

    /**
     * Get <p>元素类型。取值有：</p><li>Video：视频元素。</li><li>Audio：音频元素。</li><li>Image：图片元素。</li><li>Transition：转场元素。</li><li>Subtitle：字幕元素。</li><li>Empty：空白元素。</li> 
     * @return Type <p>元素类型。取值有：</p><li>Video：视频元素。</li><li>Audio：音频元素。</li><li>Image：图片元素。</li><li>Transition：转场元素。</li><li>Subtitle：字幕元素。</li><li>Empty：空白元素。</li>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>元素类型。取值有：</p><li>Video：视频元素。</li><li>Audio：音频元素。</li><li>Image：图片元素。</li><li>Transition：转场元素。</li><li>Subtitle：字幕元素。</li><li>Empty：空白元素。</li>
     * @param Type <p>元素类型。取值有：</p><li>Video：视频元素。</li><li>Audio：音频元素。</li><li>Image：图片元素。</li><li>Transition：转场元素。</li><li>Subtitle：字幕元素。</li><li>Empty：空白元素。</li>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>视频元素，当 Type = Video 时有效。</p> 
     * @return Video <p>视频元素，当 Type = Video 时有效。</p>
     */
    public ComposeVideoItem getVideo() {
        return this.Video;
    }

    /**
     * Set <p>视频元素，当 Type = Video 时有效。</p>
     * @param Video <p>视频元素，当 Type = Video 时有效。</p>
     */
    public void setVideo(ComposeVideoItem Video) {
        this.Video = Video;
    }

    /**
     * Get <p>音频元素，当 Type = Audio 时有效。</p> 
     * @return Audio <p>音频元素，当 Type = Audio 时有效。</p>
     */
    public ComposeAudioItem getAudio() {
        return this.Audio;
    }

    /**
     * Set <p>音频元素，当 Type = Audio 时有效。</p>
     * @param Audio <p>音频元素，当 Type = Audio 时有效。</p>
     */
    public void setAudio(ComposeAudioItem Audio) {
        this.Audio = Audio;
    }

    /**
     * Get <p>图片元素，当 Type = Image 时有效。</p> 
     * @return Image <p>图片元素，当 Type = Image 时有效。</p>
     */
    public ComposeImageItem getImage() {
        return this.Image;
    }

    /**
     * Set <p>图片元素，当 Type = Image 时有效。</p>
     * @param Image <p>图片元素，当 Type = Image 时有效。</p>
     */
    public void setImage(ComposeImageItem Image) {
        this.Image = Image;
    }

    /**
     * Get <p>转场元素，当 Type = Transition 时有效。</p> 
     * @return Transition <p>转场元素，当 Type = Transition 时有效。</p>
     */
    public ComposeTransitionItem getTransition() {
        return this.Transition;
    }

    /**
     * Set <p>转场元素，当 Type = Transition 时有效。</p>
     * @param Transition <p>转场元素，当 Type = Transition 时有效。</p>
     */
    public void setTransition(ComposeTransitionItem Transition) {
        this.Transition = Transition;
    }

    /**
     * Get <p>字幕元素，当&nbsp;Type = Subtitle 时有效。</p> 
     * @return Subtitle <p>字幕元素，当&nbsp;Type = Subtitle 时有效。</p>
     */
    public ComposeSubtitleItem getSubtitle() {
        return this.Subtitle;
    }

    /**
     * Set <p>字幕元素，当&nbsp;Type = Subtitle 时有效。</p>
     * @param Subtitle <p>字幕元素，当&nbsp;Type = Subtitle 时有效。</p>
     */
    public void setSubtitle(ComposeSubtitleItem Subtitle) {
        this.Subtitle = Subtitle;
    }

    /**
     * Get <p>空白元素，当 Type = Empty 时有效。用于时间轴的占位。</p> 
     * @return Empty <p>空白元素，当 Type = Empty 时有效。用于时间轴的占位。</p>
     */
    public ComposeEmptyItem getEmpty() {
        return this.Empty;
    }

    /**
     * Set <p>空白元素，当 Type = Empty 时有效。用于时间轴的占位。</p>
     * @param Empty <p>空白元素，当 Type = Empty 时有效。用于时间轴的占位。</p>
     */
    public void setEmpty(ComposeEmptyItem Empty) {
        this.Empty = Empty;
    }

    public ComposeMediaItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComposeMediaItem(ComposeMediaItem source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Video != null) {
            this.Video = new ComposeVideoItem(source.Video);
        }
        if (source.Audio != null) {
            this.Audio = new ComposeAudioItem(source.Audio);
        }
        if (source.Image != null) {
            this.Image = new ComposeImageItem(source.Image);
        }
        if (source.Transition != null) {
            this.Transition = new ComposeTransitionItem(source.Transition);
        }
        if (source.Subtitle != null) {
            this.Subtitle = new ComposeSubtitleItem(source.Subtitle);
        }
        if (source.Empty != null) {
            this.Empty = new ComposeEmptyItem(source.Empty);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "Video.", this.Video);
        this.setParamObj(map, prefix + "Audio.", this.Audio);
        this.setParamObj(map, prefix + "Image.", this.Image);
        this.setParamObj(map, prefix + "Transition.", this.Transition);
        this.setParamObj(map, prefix + "Subtitle.", this.Subtitle);
        this.setParamObj(map, prefix + "Empty.", this.Empty);

    }
}

