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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloneViralOutputConfig extends AbstractModel {

    /**
    * <p>存储模式。</p><p>枚举值：</p><ul><li>Temporary： 临时存储，生成的视频文件不会存储到云点播，可在事件通知中获取到临时访问的 URL，有效期 7 天。</li><li>Permanent： 永久存储，生成的视频文件将存储到云点播，可在事件通知中获取到 FileId。</li></ul><p>默认值：Temporary</p>
    */
    @SerializedName("StorageMode")
    @Expose
    private String StorageMode;

    /**
    * <p>输出媒体文件名，最长 64 个字符。缺省由系统指定生成文件名。</p>
    */
    @SerializedName("MediaName")
    @Expose
    private String MediaName;

    /**
    * <p>分类ID，用于对媒体进行分类管理，可通过 <a href="/document/product/266/7812">创建分类</a> 接口，创建分类，获得分类 ID。<li>默认值：0，表示其他分类。</li></p>
    */
    @SerializedName("ClassId")
    @Expose
    private Long ClassId;

    /**
    * <p>输出文件的过期时间，超过该时间文件将被删除，默认为永久不过期，格式按照 ISO 8601标准表示，详见 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式说明</a>。</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * <p>输出时长，必须为整数；0 表示跟随参考视频。</p><p>单位：秒。</p><p>未传或为 0 时跟随参考视频，非零时 flash 支持 4 至 15 秒、script+pro 支持 4 至 30 秒、motion+pro 支持 4 至 120 秒，且不能超过参考视频时长，负数、小数和超出当前模式档位范围的值均会报参数错误。</p>
    */
    @SerializedName("Duration")
    @Expose
    private Float Duration;

    /**
    * <p>分辨率。 </p><p>入参限制：支持 720P、1080P</p>
    */
    @SerializedName("Resolution")
    @Expose
    private String Resolution;

    /**
    * <p>宽高比。</p><p>入参限制：16:9、4:3、1:1、3:4、9:16、21:9、adaptive。adaptive 仅 pro 支持。为空时按参考视频方向选择。</p>
    */
    @SerializedName("AspectRatio")
    @Expose
    private String AspectRatio;

    /**
    * <p>模式。</p><p>枚举值：</p><ul><li>pro： 专业版</li><li>flash： 高级版</li></ul><p>默认值：flash</p>
    */
    @SerializedName("ModelTier")
    @Expose
    private String ModelTier;

    /**
     * Get <p>存储模式。</p><p>枚举值：</p><ul><li>Temporary： 临时存储，生成的视频文件不会存储到云点播，可在事件通知中获取到临时访问的 URL，有效期 7 天。</li><li>Permanent： 永久存储，生成的视频文件将存储到云点播，可在事件通知中获取到 FileId。</li></ul><p>默认值：Temporary</p> 
     * @return StorageMode <p>存储模式。</p><p>枚举值：</p><ul><li>Temporary： 临时存储，生成的视频文件不会存储到云点播，可在事件通知中获取到临时访问的 URL，有效期 7 天。</li><li>Permanent： 永久存储，生成的视频文件将存储到云点播，可在事件通知中获取到 FileId。</li></ul><p>默认值：Temporary</p>
     */
    public String getStorageMode() {
        return this.StorageMode;
    }

    /**
     * Set <p>存储模式。</p><p>枚举值：</p><ul><li>Temporary： 临时存储，生成的视频文件不会存储到云点播，可在事件通知中获取到临时访问的 URL，有效期 7 天。</li><li>Permanent： 永久存储，生成的视频文件将存储到云点播，可在事件通知中获取到 FileId。</li></ul><p>默认值：Temporary</p>
     * @param StorageMode <p>存储模式。</p><p>枚举值：</p><ul><li>Temporary： 临时存储，生成的视频文件不会存储到云点播，可在事件通知中获取到临时访问的 URL，有效期 7 天。</li><li>Permanent： 永久存储，生成的视频文件将存储到云点播，可在事件通知中获取到 FileId。</li></ul><p>默认值：Temporary</p>
     */
    public void setStorageMode(String StorageMode) {
        this.StorageMode = StorageMode;
    }

    /**
     * Get <p>输出媒体文件名，最长 64 个字符。缺省由系统指定生成文件名。</p> 
     * @return MediaName <p>输出媒体文件名，最长 64 个字符。缺省由系统指定生成文件名。</p>
     */
    public String getMediaName() {
        return this.MediaName;
    }

    /**
     * Set <p>输出媒体文件名，最长 64 个字符。缺省由系统指定生成文件名。</p>
     * @param MediaName <p>输出媒体文件名，最长 64 个字符。缺省由系统指定生成文件名。</p>
     */
    public void setMediaName(String MediaName) {
        this.MediaName = MediaName;
    }

    /**
     * Get <p>分类ID，用于对媒体进行分类管理，可通过 <a href="/document/product/266/7812">创建分类</a> 接口，创建分类，获得分类 ID。<li>默认值：0，表示其他分类。</li></p> 
     * @return ClassId <p>分类ID，用于对媒体进行分类管理，可通过 <a href="/document/product/266/7812">创建分类</a> 接口，创建分类，获得分类 ID。<li>默认值：0，表示其他分类。</li></p>
     */
    public Long getClassId() {
        return this.ClassId;
    }

    /**
     * Set <p>分类ID，用于对媒体进行分类管理，可通过 <a href="/document/product/266/7812">创建分类</a> 接口，创建分类，获得分类 ID。<li>默认值：0，表示其他分类。</li></p>
     * @param ClassId <p>分类ID，用于对媒体进行分类管理，可通过 <a href="/document/product/266/7812">创建分类</a> 接口，创建分类，获得分类 ID。<li>默认值：0，表示其他分类。</li></p>
     */
    public void setClassId(Long ClassId) {
        this.ClassId = ClassId;
    }

    /**
     * Get <p>输出文件的过期时间，超过该时间文件将被删除，默认为永久不过期，格式按照 ISO 8601标准表示，详见 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式说明</a>。</p> 
     * @return ExpireTime <p>输出文件的过期时间，超过该时间文件将被删除，默认为永久不过期，格式按照 ISO 8601标准表示，详见 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式说明</a>。</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>输出文件的过期时间，超过该时间文件将被删除，默认为永久不过期，格式按照 ISO 8601标准表示，详见 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式说明</a>。</p>
     * @param ExpireTime <p>输出文件的过期时间，超过该时间文件将被删除，默认为永久不过期，格式按照 ISO 8601标准表示，详见 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式说明</a>。</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get <p>输出时长，必须为整数；0 表示跟随参考视频。</p><p>单位：秒。</p><p>未传或为 0 时跟随参考视频，非零时 flash 支持 4 至 15 秒、script+pro 支持 4 至 30 秒、motion+pro 支持 4 至 120 秒，且不能超过参考视频时长，负数、小数和超出当前模式档位范围的值均会报参数错误。</p> 
     * @return Duration <p>输出时长，必须为整数；0 表示跟随参考视频。</p><p>单位：秒。</p><p>未传或为 0 时跟随参考视频，非零时 flash 支持 4 至 15 秒、script+pro 支持 4 至 30 秒、motion+pro 支持 4 至 120 秒，且不能超过参考视频时长，负数、小数和超出当前模式档位范围的值均会报参数错误。</p>
     */
    public Float getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>输出时长，必须为整数；0 表示跟随参考视频。</p><p>单位：秒。</p><p>未传或为 0 时跟随参考视频，非零时 flash 支持 4 至 15 秒、script+pro 支持 4 至 30 秒、motion+pro 支持 4 至 120 秒，且不能超过参考视频时长，负数、小数和超出当前模式档位范围的值均会报参数错误。</p>
     * @param Duration <p>输出时长，必须为整数；0 表示跟随参考视频。</p><p>单位：秒。</p><p>未传或为 0 时跟随参考视频，非零时 flash 支持 4 至 15 秒、script+pro 支持 4 至 30 秒、motion+pro 支持 4 至 120 秒，且不能超过参考视频时长，负数、小数和超出当前模式档位范围的值均会报参数错误。</p>
     */
    public void setDuration(Float Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>分辨率。 </p><p>入参限制：支持 720P、1080P</p> 
     * @return Resolution <p>分辨率。 </p><p>入参限制：支持 720P、1080P</p>
     */
    public String getResolution() {
        return this.Resolution;
    }

    /**
     * Set <p>分辨率。 </p><p>入参限制：支持 720P、1080P</p>
     * @param Resolution <p>分辨率。 </p><p>入参限制：支持 720P、1080P</p>
     */
    public void setResolution(String Resolution) {
        this.Resolution = Resolution;
    }

    /**
     * Get <p>宽高比。</p><p>入参限制：16:9、4:3、1:1、3:4、9:16、21:9、adaptive。adaptive 仅 pro 支持。为空时按参考视频方向选择。</p> 
     * @return AspectRatio <p>宽高比。</p><p>入参限制：16:9、4:3、1:1、3:4、9:16、21:9、adaptive。adaptive 仅 pro 支持。为空时按参考视频方向选择。</p>
     */
    public String getAspectRatio() {
        return this.AspectRatio;
    }

    /**
     * Set <p>宽高比。</p><p>入参限制：16:9、4:3、1:1、3:4、9:16、21:9、adaptive。adaptive 仅 pro 支持。为空时按参考视频方向选择。</p>
     * @param AspectRatio <p>宽高比。</p><p>入参限制：16:9、4:3、1:1、3:4、9:16、21:9、adaptive。adaptive 仅 pro 支持。为空时按参考视频方向选择。</p>
     */
    public void setAspectRatio(String AspectRatio) {
        this.AspectRatio = AspectRatio;
    }

    /**
     * Get <p>模式。</p><p>枚举值：</p><ul><li>pro： 专业版</li><li>flash： 高级版</li></ul><p>默认值：flash</p> 
     * @return ModelTier <p>模式。</p><p>枚举值：</p><ul><li>pro： 专业版</li><li>flash： 高级版</li></ul><p>默认值：flash</p>
     */
    public String getModelTier() {
        return this.ModelTier;
    }

    /**
     * Set <p>模式。</p><p>枚举值：</p><ul><li>pro： 专业版</li><li>flash： 高级版</li></ul><p>默认值：flash</p>
     * @param ModelTier <p>模式。</p><p>枚举值：</p><ul><li>pro： 专业版</li><li>flash： 高级版</li></ul><p>默认值：flash</p>
     */
    public void setModelTier(String ModelTier) {
        this.ModelTier = ModelTier;
    }

    public CloneViralOutputConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloneViralOutputConfig(CloneViralOutputConfig source) {
        if (source.StorageMode != null) {
            this.StorageMode = new String(source.StorageMode);
        }
        if (source.MediaName != null) {
            this.MediaName = new String(source.MediaName);
        }
        if (source.ClassId != null) {
            this.ClassId = new Long(source.ClassId);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.Duration != null) {
            this.Duration = new Float(source.Duration);
        }
        if (source.Resolution != null) {
            this.Resolution = new String(source.Resolution);
        }
        if (source.AspectRatio != null) {
            this.AspectRatio = new String(source.AspectRatio);
        }
        if (source.ModelTier != null) {
            this.ModelTier = new String(source.ModelTier);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StorageMode", this.StorageMode);
        this.setParamSimple(map, prefix + "MediaName", this.MediaName);
        this.setParamSimple(map, prefix + "ClassId", this.ClassId);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamSimple(map, prefix + "Resolution", this.Resolution);
        this.setParamSimple(map, prefix + "AspectRatio", this.AspectRatio);
        this.setParamSimple(map, prefix + "ModelTier", this.ModelTier);

    }
}

