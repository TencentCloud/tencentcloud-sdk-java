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
package com.tencentcloudapi.wedata.v20250806.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WorkflowRetryConfig extends AbstractModel {

    /**
    * <p>任务重试模式</p><p>枚举值：</p><ul><li>FAILURE： 失败自动重试</li><li>NONE： 从不重试</li></ul><p>默认值：FAILURE</p><p>大小写不敏感</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
     * Get <p>任务重试模式</p><p>枚举值：</p><ul><li>FAILURE： 失败自动重试</li><li>NONE： 从不重试</li></ul><p>默认值：FAILURE</p><p>大小写不敏感</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Mode <p>任务重试模式</p><p>枚举值：</p><ul><li>FAILURE： 失败自动重试</li><li>NONE： 从不重试</li></ul><p>默认值：FAILURE</p><p>大小写不敏感</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>任务重试模式</p><p>枚举值：</p><ul><li>FAILURE： 失败自动重试</li><li>NONE： 从不重试</li></ul><p>默认值：FAILURE</p><p>大小写不敏感</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Mode <p>任务重试模式</p><p>枚举值：</p><ul><li>FAILURE： 失败自动重试</li><li>NONE： 从不重试</li></ul><p>默认值：FAILURE</p><p>大小写不敏感</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    public WorkflowRetryConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WorkflowRetryConfig(WorkflowRetryConfig source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);

    }
}

