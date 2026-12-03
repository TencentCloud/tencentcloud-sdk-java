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

public class ImageEraseObjectConfig extends AbstractModel {

    /**
    * <p>能力配置开关，可选值：</p><p>ON：开启；<br>OFF：关闭。<br>默认值：ON。</p>
    */
    @SerializedName("Switch")
    @Expose
    private String Switch;

    /**
    * <p>涂抹擦除的mask文件输入信息</p>
    */
    @SerializedName("MaskInfo")
    @Expose
    private MediaInputInfo MaskInfo;

    /**
    * <p>不同擦除能力的模型档位，可选值：</p><p>枚举值：</p><p>erase-lite： 偏向擦除速度和性价比<br>erase-flash： 偏向擦除效果</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>当需要进行场景化自动擦除，设定需要擦除的对象。</p>
    */
    @SerializedName("ErasePrompt")
    @Expose
    private String ErasePrompt;

    /**
     * Get <p>能力配置开关，可选值：</p><p>ON：开启；<br>OFF：关闭。<br>默认值：ON。</p> 
     * @return Switch <p>能力配置开关，可选值：</p><p>ON：开启；<br>OFF：关闭。<br>默认值：ON。</p>
     */
    public String getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>能力配置开关，可选值：</p><p>ON：开启；<br>OFF：关闭。<br>默认值：ON。</p>
     * @param Switch <p>能力配置开关，可选值：</p><p>ON：开启；<br>OFF：关闭。<br>默认值：ON。</p>
     */
    public void setSwitch(String Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>涂抹擦除的mask文件输入信息</p> 
     * @return MaskInfo <p>涂抹擦除的mask文件输入信息</p>
     */
    public MediaInputInfo getMaskInfo() {
        return this.MaskInfo;
    }

    /**
     * Set <p>涂抹擦除的mask文件输入信息</p>
     * @param MaskInfo <p>涂抹擦除的mask文件输入信息</p>
     */
    public void setMaskInfo(MediaInputInfo MaskInfo) {
        this.MaskInfo = MaskInfo;
    }

    /**
     * Get <p>不同擦除能力的模型档位，可选值：</p><p>枚举值：</p><p>erase-lite： 偏向擦除速度和性价比<br>erase-flash： 偏向擦除效果</p> 
     * @return Model <p>不同擦除能力的模型档位，可选值：</p><p>枚举值：</p><p>erase-lite： 偏向擦除速度和性价比<br>erase-flash： 偏向擦除效果</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>不同擦除能力的模型档位，可选值：</p><p>枚举值：</p><p>erase-lite： 偏向擦除速度和性价比<br>erase-flash： 偏向擦除效果</p>
     * @param Model <p>不同擦除能力的模型档位，可选值：</p><p>枚举值：</p><p>erase-lite： 偏向擦除速度和性价比<br>erase-flash： 偏向擦除效果</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>当需要进行场景化自动擦除，设定需要擦除的对象。</p> 
     * @return ErasePrompt <p>当需要进行场景化自动擦除，设定需要擦除的对象。</p>
     */
    public String getErasePrompt() {
        return this.ErasePrompt;
    }

    /**
     * Set <p>当需要进行场景化自动擦除，设定需要擦除的对象。</p>
     * @param ErasePrompt <p>当需要进行场景化自动擦除，设定需要擦除的对象。</p>
     */
    public void setErasePrompt(String ErasePrompt) {
        this.ErasePrompt = ErasePrompt;
    }

    public ImageEraseObjectConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImageEraseObjectConfig(ImageEraseObjectConfig source) {
        if (source.Switch != null) {
            this.Switch = new String(source.Switch);
        }
        if (source.MaskInfo != null) {
            this.MaskInfo = new MediaInputInfo(source.MaskInfo);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.ErasePrompt != null) {
            this.ErasePrompt = new String(source.ErasePrompt);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamObj(map, prefix + "MaskInfo.", this.MaskInfo);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "ErasePrompt", this.ErasePrompt);

    }
}

