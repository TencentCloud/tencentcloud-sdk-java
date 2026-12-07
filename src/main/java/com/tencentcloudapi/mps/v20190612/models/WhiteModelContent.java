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

public class WhiteModelContent extends AbstractModel {

    /**
    * <p>片段类型</p><p>枚举值：</p><ul><li>text： 提示词</li><li>image_url： 参考图片URL</li><li>blender_url： blender工程文件URL</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>文本内容（type=&quot;text&quot; 时必填）</p>
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * <p>URL地址内容</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
     * Get <p>片段类型</p><p>枚举值：</p><ul><li>text： 提示词</li><li>image_url： 参考图片URL</li><li>blender_url： blender工程文件URL</li></ul> 
     * @return Type <p>片段类型</p><p>枚举值：</p><ul><li>text： 提示词</li><li>image_url： 参考图片URL</li><li>blender_url： blender工程文件URL</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>片段类型</p><p>枚举值：</p><ul><li>text： 提示词</li><li>image_url： 参考图片URL</li><li>blender_url： blender工程文件URL</li></ul>
     * @param Type <p>片段类型</p><p>枚举值：</p><ul><li>text： 提示词</li><li>image_url： 参考图片URL</li><li>blender_url： blender工程文件URL</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>文本内容（type=&quot;text&quot; 时必填）</p> 
     * @return Text <p>文本内容（type=&quot;text&quot; 时必填）</p>
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set <p>文本内容（type=&quot;text&quot; 时必填）</p>
     * @param Text <p>文本内容（type=&quot;text&quot; 时必填）</p>
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get <p>URL地址内容</p> 
     * @return Url <p>URL地址内容</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>URL地址内容</p>
     * @param Url <p>URL地址内容</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    public WhiteModelContent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WhiteModelContent(WhiteModelContent source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamSimple(map, prefix + "Url", this.Url);

    }
}

