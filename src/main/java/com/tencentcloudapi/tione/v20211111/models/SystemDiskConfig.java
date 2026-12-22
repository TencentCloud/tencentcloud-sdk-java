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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SystemDiskConfig extends AbstractModel {

    /**
    * <p>系统盘类型：1-云硬盘，0-临时存储</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SystemDiskType")
    @Expose
    private Long SystemDiskType;

    /**
    * <p>云硬盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CBSDisk")
    @Expose
    private CBSDisk CBSDisk;

    /**
     * Get <p>系统盘类型：1-云硬盘，0-临时存储</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SystemDiskType <p>系统盘类型：1-云硬盘，0-临时存储</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSystemDiskType() {
        return this.SystemDiskType;
    }

    /**
     * Set <p>系统盘类型：1-云硬盘，0-临时存储</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SystemDiskType <p>系统盘类型：1-云硬盘，0-临时存储</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSystemDiskType(Long SystemDiskType) {
        this.SystemDiskType = SystemDiskType;
    }

    /**
     * Get <p>云硬盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CBSDisk <p>云硬盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CBSDisk getCBSDisk() {
        return this.CBSDisk;
    }

    /**
     * Set <p>云硬盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CBSDisk <p>云硬盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCBSDisk(CBSDisk CBSDisk) {
        this.CBSDisk = CBSDisk;
    }

    public SystemDiskConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SystemDiskConfig(SystemDiskConfig source) {
        if (source.SystemDiskType != null) {
            this.SystemDiskType = new Long(source.SystemDiskType);
        }
        if (source.CBSDisk != null) {
            this.CBSDisk = new CBSDisk(source.CBSDisk);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SystemDiskType", this.SystemDiskType);
        this.setParamObj(map, prefix + "CBSDisk.", this.CBSDisk);

    }
}

