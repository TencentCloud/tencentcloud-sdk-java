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
package com.tencentcloudapi.trocket.v20230308.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ResourcePermVo extends AbstractModel {

    /**
    * <p>是否有消息的读权限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PermRead")
    @Expose
    private Boolean PermRead;

    /**
    * <p>是否有消息的写权限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PermWrite")
    @Expose
    private Boolean PermWrite;

    /**
     * Get <p>是否有消息的读权限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PermRead <p>是否有消息的读权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getPermRead() {
        return this.PermRead;
    }

    /**
     * Set <p>是否有消息的读权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PermRead <p>是否有消息的读权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPermRead(Boolean PermRead) {
        this.PermRead = PermRead;
    }

    /**
     * Get <p>是否有消息的写权限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PermWrite <p>是否有消息的写权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getPermWrite() {
        return this.PermWrite;
    }

    /**
     * Set <p>是否有消息的写权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PermWrite <p>是否有消息的写权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPermWrite(Boolean PermWrite) {
        this.PermWrite = PermWrite;
    }

    public ResourcePermVo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourcePermVo(ResourcePermVo source) {
        if (source.PermRead != null) {
            this.PermRead = new Boolean(source.PermRead);
        }
        if (source.PermWrite != null) {
            this.PermWrite = new Boolean(source.PermWrite);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PermRead", this.PermRead);
        this.setParamSimple(map, prefix + "PermWrite", this.PermWrite);

    }
}

