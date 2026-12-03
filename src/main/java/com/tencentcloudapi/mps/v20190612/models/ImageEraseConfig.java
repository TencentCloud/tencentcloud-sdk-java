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

public class ImageEraseConfig extends AbstractModel {

    /**
    * <p>图标擦除配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImageEraseLogo")
    @Expose
    private ImageEraseLogoConfig ImageEraseLogo;

    /**
    * <p>通用图像物体擦除</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImageEraseObject")
    @Expose
    private ImageEraseObjectConfig ImageEraseObject;

    /**
     * Get <p>图标擦除配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImageEraseLogo <p>图标擦除配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ImageEraseLogoConfig getImageEraseLogo() {
        return this.ImageEraseLogo;
    }

    /**
     * Set <p>图标擦除配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImageEraseLogo <p>图标擦除配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImageEraseLogo(ImageEraseLogoConfig ImageEraseLogo) {
        this.ImageEraseLogo = ImageEraseLogo;
    }

    /**
     * Get <p>通用图像物体擦除</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImageEraseObject <p>通用图像物体擦除</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ImageEraseObjectConfig getImageEraseObject() {
        return this.ImageEraseObject;
    }

    /**
     * Set <p>通用图像物体擦除</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImageEraseObject <p>通用图像物体擦除</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImageEraseObject(ImageEraseObjectConfig ImageEraseObject) {
        this.ImageEraseObject = ImageEraseObject;
    }

    public ImageEraseConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImageEraseConfig(ImageEraseConfig source) {
        if (source.ImageEraseLogo != null) {
            this.ImageEraseLogo = new ImageEraseLogoConfig(source.ImageEraseLogo);
        }
        if (source.ImageEraseObject != null) {
            this.ImageEraseObject = new ImageEraseObjectConfig(source.ImageEraseObject);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "ImageEraseLogo.", this.ImageEraseLogo);
        this.setParamObj(map, prefix + "ImageEraseObject.", this.ImageEraseObject);

    }
}

