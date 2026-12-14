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
package com.tencentcloudapi.tke.v20180525.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ImageCacheSizeRange extends AbstractModel {

    /**
    * <p>动态扩容镜像缓存盘下限</p>
    */
    @SerializedName("Min")
    @Expose
    private Long Min;

    /**
    * <p>动态扩容镜像缓存盘最大值</p>
    */
    @SerializedName("Max")
    @Expose
    private Long Max;

    /**
    * <p>动态扩容镜像缓存盘每次扩容大小</p>
    */
    @SerializedName("Step")
    @Expose
    private Long Step;

    /**
     * Get <p>动态扩容镜像缓存盘下限</p> 
     * @return Min <p>动态扩容镜像缓存盘下限</p>
     */
    public Long getMin() {
        return this.Min;
    }

    /**
     * Set <p>动态扩容镜像缓存盘下限</p>
     * @param Min <p>动态扩容镜像缓存盘下限</p>
     */
    public void setMin(Long Min) {
        this.Min = Min;
    }

    /**
     * Get <p>动态扩容镜像缓存盘最大值</p> 
     * @return Max <p>动态扩容镜像缓存盘最大值</p>
     */
    public Long getMax() {
        return this.Max;
    }

    /**
     * Set <p>动态扩容镜像缓存盘最大值</p>
     * @param Max <p>动态扩容镜像缓存盘最大值</p>
     */
    public void setMax(Long Max) {
        this.Max = Max;
    }

    /**
     * Get <p>动态扩容镜像缓存盘每次扩容大小</p> 
     * @return Step <p>动态扩容镜像缓存盘每次扩容大小</p>
     */
    public Long getStep() {
        return this.Step;
    }

    /**
     * Set <p>动态扩容镜像缓存盘每次扩容大小</p>
     * @param Step <p>动态扩容镜像缓存盘每次扩容大小</p>
     */
    public void setStep(Long Step) {
        this.Step = Step;
    }

    public ImageCacheSizeRange() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImageCacheSizeRange(ImageCacheSizeRange source) {
        if (source.Min != null) {
            this.Min = new Long(source.Min);
        }
        if (source.Max != null) {
            this.Max = new Long(source.Max);
        }
        if (source.Step != null) {
            this.Step = new Long(source.Step);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Min", this.Min);
        this.setParamSimple(map, prefix + "Max", this.Max);
        this.setParamSimple(map, prefix + "Step", this.Step);

    }
}

