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

public class CloneViralTaskInput extends AbstractModel {

    /**
    * <p>爆款复刻输入文件信息。</p>
    */
    @SerializedName("FileInfos")
    @Expose
    private CloneViralInputFileInfo [] FileInfos;

    /**
    * <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
    */
    @SerializedName("Product")
    @Expose
    private CloneViralProduct Product;

    /**
    * <p>内容/风格相关参数。</p>
    */
    @SerializedName("Content")
    @Expose
    private CloneViralContent Content;

    /**
    * <p>模特形象相关参数。</p>
    */
    @SerializedName("Persona")
    @Expose
    private CloneViralPersona Persona;

    /**
    * <p>其他参考素材（如背景、服装）。</p>
    */
    @SerializedName("Reference")
    @Expose
    private CloneViralReference Reference;

    /**
    * <p>输出配置信息。</p>
    */
    @SerializedName("OutputConfig")
    @Expose
    private CloneViralOutputConfig OutputConfig;

    /**
     * Get <p>爆款复刻输入文件信息。</p> 
     * @return FileInfos <p>爆款复刻输入文件信息。</p>
     */
    public CloneViralInputFileInfo [] getFileInfos() {
        return this.FileInfos;
    }

    /**
     * Set <p>爆款复刻输入文件信息。</p>
     * @param FileInfos <p>爆款复刻输入文件信息。</p>
     */
    public void setFileInfos(CloneViralInputFileInfo [] FileInfos) {
        this.FileInfos = FileInfos;
    }

    /**
     * Get <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p> 
     * @return Mode <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
     * @param Mode <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>产品信息。当生成模式 为 script 和 motion 时必填。</p> 
     * @return Product <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
     */
    public CloneViralProduct getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
     * @param Product <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
     */
    public void setProduct(CloneViralProduct Product) {
        this.Product = Product;
    }

    /**
     * Get <p>内容/风格相关参数。</p> 
     * @return Content <p>内容/风格相关参数。</p>
     */
    public CloneViralContent getContent() {
        return this.Content;
    }

    /**
     * Set <p>内容/风格相关参数。</p>
     * @param Content <p>内容/风格相关参数。</p>
     */
    public void setContent(CloneViralContent Content) {
        this.Content = Content;
    }

    /**
     * Get <p>模特形象相关参数。</p> 
     * @return Persona <p>模特形象相关参数。</p>
     */
    public CloneViralPersona getPersona() {
        return this.Persona;
    }

    /**
     * Set <p>模特形象相关参数。</p>
     * @param Persona <p>模特形象相关参数。</p>
     */
    public void setPersona(CloneViralPersona Persona) {
        this.Persona = Persona;
    }

    /**
     * Get <p>其他参考素材（如背景、服装）。</p> 
     * @return Reference <p>其他参考素材（如背景、服装）。</p>
     */
    public CloneViralReference getReference() {
        return this.Reference;
    }

    /**
     * Set <p>其他参考素材（如背景、服装）。</p>
     * @param Reference <p>其他参考素材（如背景、服装）。</p>
     */
    public void setReference(CloneViralReference Reference) {
        this.Reference = Reference;
    }

    /**
     * Get <p>输出配置信息。</p> 
     * @return OutputConfig <p>输出配置信息。</p>
     */
    public CloneViralOutputConfig getOutputConfig() {
        return this.OutputConfig;
    }

    /**
     * Set <p>输出配置信息。</p>
     * @param OutputConfig <p>输出配置信息。</p>
     */
    public void setOutputConfig(CloneViralOutputConfig OutputConfig) {
        this.OutputConfig = OutputConfig;
    }

    public CloneViralTaskInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloneViralTaskInput(CloneViralTaskInput source) {
        if (source.FileInfos != null) {
            this.FileInfos = new CloneViralInputFileInfo[source.FileInfos.length];
            for (int i = 0; i < source.FileInfos.length; i++) {
                this.FileInfos[i] = new CloneViralInputFileInfo(source.FileInfos[i]);
            }
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Product != null) {
            this.Product = new CloneViralProduct(source.Product);
        }
        if (source.Content != null) {
            this.Content = new CloneViralContent(source.Content);
        }
        if (source.Persona != null) {
            this.Persona = new CloneViralPersona(source.Persona);
        }
        if (source.Reference != null) {
            this.Reference = new CloneViralReference(source.Reference);
        }
        if (source.OutputConfig != null) {
            this.OutputConfig = new CloneViralOutputConfig(source.OutputConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "FileInfos.", this.FileInfos);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "Product.", this.Product);
        this.setParamObj(map, prefix + "Content.", this.Content);
        this.setParamObj(map, prefix + "Persona.", this.Persona);
        this.setParamObj(map, prefix + "Reference.", this.Reference);
        this.setParamObj(map, prefix + "OutputConfig.", this.OutputConfig);

    }
}

