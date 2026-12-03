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

public class AiExpansionConfig extends AbstractModel {

    /**
    * <p>能力配置开关，可选值：  ON：开启； OFF：关闭。 默认值：ON。</p>
    */
    @SerializedName("Switch")
    @Expose
    private String Switch;

    /**
    * <p>扩图目标比例，需与 Width 或 Height 之一搭配使用，用于推算另一边（Width、Height 都指定时忽略）</p><p>入参限制：当前支持&quot;1:1&quot; &quot;3:2&quot; &quot;2:3&quot; &quot;3:4&quot; &quot;4:3&quot; &quot;4:5&quot; &quot;5:4&quot; &quot;9:16&quot; &quot;16:9&quot; &quot;21:9&quot;</p>
    */
    @SerializedName("AspectRatio")
    @Expose
    private String AspectRatio;

    /**
    * <p>目标宽度，需与 Height 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
    */
    @SerializedName("Width")
    @Expose
    private Long Width;

    /**
    * <p>目标高度。需与 Width 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
    */
    @SerializedName("Height")
    @Expose
    private Long Height;

    /**
     * Get <p>能力配置开关，可选值：  ON：开启； OFF：关闭。 默认值：ON。</p> 
     * @return Switch <p>能力配置开关，可选值：  ON：开启； OFF：关闭。 默认值：ON。</p>
     */
    public String getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>能力配置开关，可选值：  ON：开启； OFF：关闭。 默认值：ON。</p>
     * @param Switch <p>能力配置开关，可选值：  ON：开启； OFF：关闭。 默认值：ON。</p>
     */
    public void setSwitch(String Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>扩图目标比例，需与 Width 或 Height 之一搭配使用，用于推算另一边（Width、Height 都指定时忽略）</p><p>入参限制：当前支持&quot;1:1&quot; &quot;3:2&quot; &quot;2:3&quot; &quot;3:4&quot; &quot;4:3&quot; &quot;4:5&quot; &quot;5:4&quot; &quot;9:16&quot; &quot;16:9&quot; &quot;21:9&quot;</p> 
     * @return AspectRatio <p>扩图目标比例，需与 Width 或 Height 之一搭配使用，用于推算另一边（Width、Height 都指定时忽略）</p><p>入参限制：当前支持&quot;1:1&quot; &quot;3:2&quot; &quot;2:3&quot; &quot;3:4&quot; &quot;4:3&quot; &quot;4:5&quot; &quot;5:4&quot; &quot;9:16&quot; &quot;16:9&quot; &quot;21:9&quot;</p>
     */
    public String getAspectRatio() {
        return this.AspectRatio;
    }

    /**
     * Set <p>扩图目标比例，需与 Width 或 Height 之一搭配使用，用于推算另一边（Width、Height 都指定时忽略）</p><p>入参限制：当前支持&quot;1:1&quot; &quot;3:2&quot; &quot;2:3&quot; &quot;3:4&quot; &quot;4:3&quot; &quot;4:5&quot; &quot;5:4&quot; &quot;9:16&quot; &quot;16:9&quot; &quot;21:9&quot;</p>
     * @param AspectRatio <p>扩图目标比例，需与 Width 或 Height 之一搭配使用，用于推算另一边（Width、Height 都指定时忽略）</p><p>入参限制：当前支持&quot;1:1&quot; &quot;3:2&quot; &quot;2:3&quot; &quot;3:4&quot; &quot;4:3&quot; &quot;4:5&quot; &quot;5:4&quot; &quot;9:16&quot; &quot;16:9&quot; &quot;21:9&quot;</p>
     */
    public void setAspectRatio(String AspectRatio) {
        this.AspectRatio = AspectRatio;
    }

    /**
     * Get <p>目标宽度，需与 Height 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p> 
     * @return Width <p>目标宽度，需与 Height 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
     */
    public Long getWidth() {
        return this.Width;
    }

    /**
     * Set <p>目标宽度，需与 Height 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
     * @param Width <p>目标宽度，需与 Height 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
     */
    public void setWidth(Long Width) {
        this.Width = Width;
    }

    /**
     * Get <p>目标高度。需与 Width 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p> 
     * @return Height <p>目标高度。需与 Width 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
     */
    public Long getHeight() {
        return this.Height;
    }

    /**
     * Set <p>目标高度。需与 Width 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
     * @param Height <p>目标高度。需与 Width 或 AspectRatio 搭配使用。 宽、高中较短的一边不能超过 2048（最大 4096×2048）</p><p>取值范围：[128, 4096]</p>
     */
    public void setHeight(Long Height) {
        this.Height = Height;
    }

    public AiExpansionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AiExpansionConfig(AiExpansionConfig source) {
        if (source.Switch != null) {
            this.Switch = new String(source.Switch);
        }
        if (source.AspectRatio != null) {
            this.AspectRatio = new String(source.AspectRatio);
        }
        if (source.Width != null) {
            this.Width = new Long(source.Width);
        }
        if (source.Height != null) {
            this.Height = new Long(source.Height);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "AspectRatio", this.AspectRatio);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "Height", this.Height);

    }
}

