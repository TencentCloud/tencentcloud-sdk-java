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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MessageContent extends AbstractModel {

    /**
    * <p>元素类型，支持：text、image_url。</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>文本内容，当 Type=text 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * <p>图片引用，当 Type=image_url 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImageUrl")
    @Expose
    private MessageImageUrl ImageUrl;

    /**
     * Get <p>元素类型，支持：text、image_url。</p> 
     * @return Type <p>元素类型，支持：text、image_url。</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>元素类型，支持：text、image_url。</p>
     * @param Type <p>元素类型，支持：text、image_url。</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>文本内容，当 Type=text 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Text <p>文本内容，当 Type=text 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set <p>文本内容，当 Type=text 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Text <p>文本内容，当 Type=text 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get <p>图片引用，当 Type=image_url 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImageUrl <p>图片引用，当 Type=image_url 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MessageImageUrl getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>图片引用，当 Type=image_url 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImageUrl <p>图片引用，当 Type=image_url 时必填。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImageUrl(MessageImageUrl ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    public MessageContent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MessageContent(MessageContent source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new MessageImageUrl(source.ImageUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamObj(map, prefix + "ImageUrl.", this.ImageUrl);

    }
}

