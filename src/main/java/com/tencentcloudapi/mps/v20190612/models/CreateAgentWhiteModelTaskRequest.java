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

public class CreateAgentWhiteModelTaskRequest extends AbstractModel {

    /**
    * <p>模型档位</p><p>枚举值：</p><ul><li>PRO： 极致质量</li><li>FLASH： 均衡主力</li><li>LITE： 快速草稿</li></ul>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>输入内容片段（至少一项）</p>
    */
    @SerializedName("Content")
    @Expose
    private WhiteModelContent [] Content;

    /**
    * <p>续写所基于的前一个任务 ID；空表示新建。</p>
    */
    @SerializedName("PreviousTaskId")
    @Expose
    private String PreviousTaskId;

    /**
    * <p>画面宽高比，形如 &quot;16:9&quot;， “4:3”， “1:1”；可空。</p>
    */
    @SerializedName("AspectRatio")
    @Expose
    private String AspectRatio;

    /**
     * Get <p>模型档位</p><p>枚举值：</p><ul><li>PRO： 极致质量</li><li>FLASH： 均衡主力</li><li>LITE： 快速草稿</li></ul> 
     * @return Model <p>模型档位</p><p>枚举值：</p><ul><li>PRO： 极致质量</li><li>FLASH： 均衡主力</li><li>LITE： 快速草稿</li></ul>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>模型档位</p><p>枚举值：</p><ul><li>PRO： 极致质量</li><li>FLASH： 均衡主力</li><li>LITE： 快速草稿</li></ul>
     * @param Model <p>模型档位</p><p>枚举值：</p><ul><li>PRO： 极致质量</li><li>FLASH： 均衡主力</li><li>LITE： 快速草稿</li></ul>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>输入内容片段（至少一项）</p> 
     * @return Content <p>输入内容片段（至少一项）</p>
     */
    public WhiteModelContent [] getContent() {
        return this.Content;
    }

    /**
     * Set <p>输入内容片段（至少一项）</p>
     * @param Content <p>输入内容片段（至少一项）</p>
     */
    public void setContent(WhiteModelContent [] Content) {
        this.Content = Content;
    }

    /**
     * Get <p>续写所基于的前一个任务 ID；空表示新建。</p> 
     * @return PreviousTaskId <p>续写所基于的前一个任务 ID；空表示新建。</p>
     */
    public String getPreviousTaskId() {
        return this.PreviousTaskId;
    }

    /**
     * Set <p>续写所基于的前一个任务 ID；空表示新建。</p>
     * @param PreviousTaskId <p>续写所基于的前一个任务 ID；空表示新建。</p>
     */
    public void setPreviousTaskId(String PreviousTaskId) {
        this.PreviousTaskId = PreviousTaskId;
    }

    /**
     * Get <p>画面宽高比，形如 &quot;16:9&quot;， “4:3”， “1:1”；可空。</p> 
     * @return AspectRatio <p>画面宽高比，形如 &quot;16:9&quot;， “4:3”， “1:1”；可空。</p>
     */
    public String getAspectRatio() {
        return this.AspectRatio;
    }

    /**
     * Set <p>画面宽高比，形如 &quot;16:9&quot;， “4:3”， “1:1”；可空。</p>
     * @param AspectRatio <p>画面宽高比，形如 &quot;16:9&quot;， “4:3”， “1:1”；可空。</p>
     */
    public void setAspectRatio(String AspectRatio) {
        this.AspectRatio = AspectRatio;
    }

    public CreateAgentWhiteModelTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentWhiteModelTaskRequest(CreateAgentWhiteModelTaskRequest source) {
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.Content != null) {
            this.Content = new WhiteModelContent[source.Content.length];
            for (int i = 0; i < source.Content.length; i++) {
                this.Content[i] = new WhiteModelContent(source.Content[i]);
            }
        }
        if (source.PreviousTaskId != null) {
            this.PreviousTaskId = new String(source.PreviousTaskId);
        }
        if (source.AspectRatio != null) {
            this.AspectRatio = new String(source.AspectRatio);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamArrayObj(map, prefix + "Content.", this.Content);
        this.setParamSimple(map, prefix + "PreviousTaskId", this.PreviousTaskId);
        this.setParamSimple(map, prefix + "AspectRatio", this.AspectRatio);

    }
}

