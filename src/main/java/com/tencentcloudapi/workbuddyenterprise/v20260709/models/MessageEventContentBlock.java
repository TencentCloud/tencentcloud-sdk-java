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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MessageEventContentBlock extends AbstractModel {

    /**
    * <p>内容块类型，用于区分文本和附件。</p><p>枚举值：</p><ul><li>TEXT： 文本内容块，使用 Text 字段。</li><li>ATTACHMENT： 附件内容块，使用 ArtifactId 和 FileName 字段。</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>文本内容块的文本；Type 为 TEXT 时用于按顺序展示用户输入。</p>
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * <p>附件对应的会话物料 ID，Type 为 ATTACHMENT 时用于识别附件并获取下载链接。</p>
    */
    @SerializedName("ArtifactId")
    @Expose
    private String ArtifactId;

    /**
    * <p>附件展示文件名，Type 为 ATTACHMENT 时可用于展示文件控件。</p>
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
     * Get <p>内容块类型，用于区分文本和附件。</p><p>枚举值：</p><ul><li>TEXT： 文本内容块，使用 Text 字段。</li><li>ATTACHMENT： 附件内容块，使用 ArtifactId 和 FileName 字段。</li></ul> 
     * @return Type <p>内容块类型，用于区分文本和附件。</p><p>枚举值：</p><ul><li>TEXT： 文本内容块，使用 Text 字段。</li><li>ATTACHMENT： 附件内容块，使用 ArtifactId 和 FileName 字段。</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>内容块类型，用于区分文本和附件。</p><p>枚举值：</p><ul><li>TEXT： 文本内容块，使用 Text 字段。</li><li>ATTACHMENT： 附件内容块，使用 ArtifactId 和 FileName 字段。</li></ul>
     * @param Type <p>内容块类型，用于区分文本和附件。</p><p>枚举值：</p><ul><li>TEXT： 文本内容块，使用 Text 字段。</li><li>ATTACHMENT： 附件内容块，使用 ArtifactId 和 FileName 字段。</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>文本内容块的文本；Type 为 TEXT 时用于按顺序展示用户输入。</p> 
     * @return Text <p>文本内容块的文本；Type 为 TEXT 时用于按顺序展示用户输入。</p>
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set <p>文本内容块的文本；Type 为 TEXT 时用于按顺序展示用户输入。</p>
     * @param Text <p>文本内容块的文本；Type 为 TEXT 时用于按顺序展示用户输入。</p>
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get <p>附件对应的会话物料 ID，Type 为 ATTACHMENT 时用于识别附件并获取下载链接。</p> 
     * @return ArtifactId <p>附件对应的会话物料 ID，Type 为 ATTACHMENT 时用于识别附件并获取下载链接。</p>
     */
    public String getArtifactId() {
        return this.ArtifactId;
    }

    /**
     * Set <p>附件对应的会话物料 ID，Type 为 ATTACHMENT 时用于识别附件并获取下载链接。</p>
     * @param ArtifactId <p>附件对应的会话物料 ID，Type 为 ATTACHMENT 时用于识别附件并获取下载链接。</p>
     */
    public void setArtifactId(String ArtifactId) {
        this.ArtifactId = ArtifactId;
    }

    /**
     * Get <p>附件展示文件名，Type 为 ATTACHMENT 时可用于展示文件控件。</p> 
     * @return FileName <p>附件展示文件名，Type 为 ATTACHMENT 时可用于展示文件控件。</p>
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set <p>附件展示文件名，Type 为 ATTACHMENT 时可用于展示文件控件。</p>
     * @param FileName <p>附件展示文件名，Type 为 ATTACHMENT 时可用于展示文件控件。</p>
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    public MessageEventContentBlock() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MessageEventContentBlock(MessageEventContentBlock source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.ArtifactId != null) {
            this.ArtifactId = new String(source.ArtifactId);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamSimple(map, prefix + "ArtifactId", this.ArtifactId);
        this.setParamSimple(map, prefix + "FileName", this.FileName);

    }
}

