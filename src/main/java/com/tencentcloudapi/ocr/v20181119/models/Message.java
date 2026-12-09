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

public class Message extends AbstractModel {

    /**
    * <p>角色，支持：system、user、assistant。</p><p>- system：系统提示词；</p><p>- user：用户提示词+图片输入；</p><p>- assistant：预留给未来多轮对话，当前请求中会被忽略。</p>
    */
    @SerializedName("Role")
    @Expose
    private String Role;

    /**
    * <p>纯文本内容。与 Contents 二选一；若同时传递，Contents 优先。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>多模态内容数组，支持文本+图片组合。与 Content 二选一；若同时传递，Contents 优先。推荐使用。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Contents")
    @Expose
    private MessageContent [] Contents;

    /**
     * Get <p>角色，支持：system、user、assistant。</p><p>- system：系统提示词；</p><p>- user：用户提示词+图片输入；</p><p>- assistant：预留给未来多轮对话，当前请求中会被忽略。</p> 
     * @return Role <p>角色，支持：system、user、assistant。</p><p>- system：系统提示词；</p><p>- user：用户提示词+图片输入；</p><p>- assistant：预留给未来多轮对话，当前请求中会被忽略。</p>
     */
    public String getRole() {
        return this.Role;
    }

    /**
     * Set <p>角色，支持：system、user、assistant。</p><p>- system：系统提示词；</p><p>- user：用户提示词+图片输入；</p><p>- assistant：预留给未来多轮对话，当前请求中会被忽略。</p>
     * @param Role <p>角色，支持：system、user、assistant。</p><p>- system：系统提示词；</p><p>- user：用户提示词+图片输入；</p><p>- assistant：预留给未来多轮对话，当前请求中会被忽略。</p>
     */
    public void setRole(String Role) {
        this.Role = Role;
    }

    /**
     * Get <p>纯文本内容。与 Contents 二选一；若同时传递，Contents 优先。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Content <p>纯文本内容。与 Contents 二选一；若同时传递，Contents 优先。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>纯文本内容。与 Contents 二选一；若同时传递，Contents 优先。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Content <p>纯文本内容。与 Contents 二选一；若同时传递，Contents 优先。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>多模态内容数组，支持文本+图片组合。与 Content 二选一；若同时传递，Contents 优先。推荐使用。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Contents <p>多模态内容数组，支持文本+图片组合。与 Content 二选一；若同时传递，Contents 优先。推荐使用。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MessageContent [] getContents() {
        return this.Contents;
    }

    /**
     * Set <p>多模态内容数组，支持文本+图片组合。与 Content 二选一；若同时传递，Contents 优先。推荐使用。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Contents <p>多模态内容数组，支持文本+图片组合。与 Content 二选一；若同时传递，Contents 优先。推荐使用。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setContents(MessageContent [] Contents) {
        this.Contents = Contents;
    }

    public Message() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Message(Message source) {
        if (source.Role != null) {
            this.Role = new String(source.Role);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.Contents != null) {
            this.Contents = new MessageContent[source.Contents.length];
            for (int i = 0; i < source.Contents.length; i++) {
                this.Contents[i] = new MessageContent(source.Contents[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Role", this.Role);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamArrayObj(map, prefix + "Contents.", this.Contents);

    }
}

