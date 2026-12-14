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

public class FaceSwapPerson extends AbstractModel {

    /**
    * <p>源人脸数组。需输入该人物的全部参考图（同一个人的不同角度/表情）。</p>
    */
    @SerializedName("SrcImages")
    @Expose
    private String [] SrcImages;

    /**
    * <p>目标人脸图。</p>
    */
    @SerializedName("DstImage")
    @Expose
    private String DstImage;

    /**
     * Get <p>源人脸数组。需输入该人物的全部参考图（同一个人的不同角度/表情）。</p> 
     * @return SrcImages <p>源人脸数组。需输入该人物的全部参考图（同一个人的不同角度/表情）。</p>
     */
    public String [] getSrcImages() {
        return this.SrcImages;
    }

    /**
     * Set <p>源人脸数组。需输入该人物的全部参考图（同一个人的不同角度/表情）。</p>
     * @param SrcImages <p>源人脸数组。需输入该人物的全部参考图（同一个人的不同角度/表情）。</p>
     */
    public void setSrcImages(String [] SrcImages) {
        this.SrcImages = SrcImages;
    }

    /**
     * Get <p>目标人脸图。</p> 
     * @return DstImage <p>目标人脸图。</p>
     */
    public String getDstImage() {
        return this.DstImage;
    }

    /**
     * Set <p>目标人脸图。</p>
     * @param DstImage <p>目标人脸图。</p>
     */
    public void setDstImage(String DstImage) {
        this.DstImage = DstImage;
    }

    public FaceSwapPerson() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FaceSwapPerson(FaceSwapPerson source) {
        if (source.SrcImages != null) {
            this.SrcImages = new String[source.SrcImages.length];
            for (int i = 0; i < source.SrcImages.length; i++) {
                this.SrcImages[i] = new String(source.SrcImages[i]);
            }
        }
        if (source.DstImage != null) {
            this.DstImage = new String(source.DstImage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SrcImages.", this.SrcImages);
        this.setParamSimple(map, prefix + "DstImage", this.DstImage);

    }
}

