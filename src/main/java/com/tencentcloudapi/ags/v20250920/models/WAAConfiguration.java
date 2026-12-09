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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WAAConfiguration extends AbstractModel {

    /**
    * <p>自定义waa镜像ID</p>
    */
    @SerializedName("ImageId")
    @Expose
    private String ImageId;

    /**
    * <p>WAA 沙箱的桌面分辨率配置，单位为像素。</p>
    */
    @SerializedName("Resolution")
    @Expose
    private Resolution Resolution;

    /**
    * <p>WAA 沙箱实例的一次性初始化脚本，在实例交付前执行。</p>
    */
    @SerializedName("InitScript")
    @Expose
    private InitScript InitScript;

    /**
     * Get <p>自定义waa镜像ID</p> 
     * @return ImageId <p>自定义waa镜像ID</p>
     */
    public String getImageId() {
        return this.ImageId;
    }

    /**
     * Set <p>自定义waa镜像ID</p>
     * @param ImageId <p>自定义waa镜像ID</p>
     */
    public void setImageId(String ImageId) {
        this.ImageId = ImageId;
    }

    /**
     * Get <p>WAA 沙箱的桌面分辨率配置，单位为像素。</p> 
     * @return Resolution <p>WAA 沙箱的桌面分辨率配置，单位为像素。</p>
     */
    public Resolution getResolution() {
        return this.Resolution;
    }

    /**
     * Set <p>WAA 沙箱的桌面分辨率配置，单位为像素。</p>
     * @param Resolution <p>WAA 沙箱的桌面分辨率配置，单位为像素。</p>
     */
    public void setResolution(Resolution Resolution) {
        this.Resolution = Resolution;
    }

    /**
     * Get <p>WAA 沙箱实例的一次性初始化脚本，在实例交付前执行。</p> 
     * @return InitScript <p>WAA 沙箱实例的一次性初始化脚本，在实例交付前执行。</p>
     */
    public InitScript getInitScript() {
        return this.InitScript;
    }

    /**
     * Set <p>WAA 沙箱实例的一次性初始化脚本，在实例交付前执行。</p>
     * @param InitScript <p>WAA 沙箱实例的一次性初始化脚本，在实例交付前执行。</p>
     */
    public void setInitScript(InitScript InitScript) {
        this.InitScript = InitScript;
    }

    public WAAConfiguration() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WAAConfiguration(WAAConfiguration source) {
        if (source.ImageId != null) {
            this.ImageId = new String(source.ImageId);
        }
        if (source.Resolution != null) {
            this.Resolution = new Resolution(source.Resolution);
        }
        if (source.InitScript != null) {
            this.InitScript = new InitScript(source.InitScript);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageId", this.ImageId);
        this.setParamObj(map, prefix + "Resolution.", this.Resolution);
        this.setParamObj(map, prefix + "InitScript.", this.InitScript);

    }
}

