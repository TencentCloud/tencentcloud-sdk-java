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

public class SessionConfigSystemPrompt extends AbstractModel {

    /**
    * append（默认，拼在基础 SP 之后）| replace（整体替换基础 SP）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * 追加或替换的内容
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
     * Get append（默认，拼在基础 SP 之后）| replace（整体替换基础 SP）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Mode append（默认，拼在基础 SP 之后）| replace（整体替换基础 SP）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set append（默认，拼在基础 SP 之后）| replace（整体替换基础 SP）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Mode append（默认，拼在基础 SP 之后）| replace（整体替换基础 SP）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get 追加或替换的内容
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Content 追加或替换的内容
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set 追加或替换的内容
注意：此字段可能返回 null，表示取不到有效值。
     * @param Content 追加或替换的内容
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    public SessionConfigSystemPrompt() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfigSystemPrompt(SessionConfigSystemPrompt source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Content", this.Content);

    }
}

