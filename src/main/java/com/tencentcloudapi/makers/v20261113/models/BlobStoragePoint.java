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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BlobStoragePoint extends AbstractModel {

    /**
    * <p>快照时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SnapshotTime")
    @Expose
    private String SnapshotTime;

    /**
    * <p>存储总大小（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TotalSizeBytes")
    @Expose
    private Long TotalSizeBytes;

    /**
    * <p>对象总数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ObjectCount")
    @Expose
    private Long ObjectCount;

    /**
     * Get <p>快照时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SnapshotTime <p>快照时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSnapshotTime() {
        return this.SnapshotTime;
    }

    /**
     * Set <p>快照时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SnapshotTime <p>快照时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSnapshotTime(String SnapshotTime) {
        this.SnapshotTime = SnapshotTime;
    }

    /**
     * Get <p>存储总大小（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TotalSizeBytes <p>存储总大小（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTotalSizeBytes() {
        return this.TotalSizeBytes;
    }

    /**
     * Set <p>存储总大小（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TotalSizeBytes <p>存储总大小（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotalSizeBytes(Long TotalSizeBytes) {
        this.TotalSizeBytes = TotalSizeBytes;
    }

    /**
     * Get <p>对象总数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ObjectCount <p>对象总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getObjectCount() {
        return this.ObjectCount;
    }

    /**
     * Set <p>对象总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ObjectCount <p>对象总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setObjectCount(Long ObjectCount) {
        this.ObjectCount = ObjectCount;
    }

    public BlobStoragePoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BlobStoragePoint(BlobStoragePoint source) {
        if (source.SnapshotTime != null) {
            this.SnapshotTime = new String(source.SnapshotTime);
        }
        if (source.TotalSizeBytes != null) {
            this.TotalSizeBytes = new Long(source.TotalSizeBytes);
        }
        if (source.ObjectCount != null) {
            this.ObjectCount = new Long(source.ObjectCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SnapshotTime", this.SnapshotTime);
        this.setParamSimple(map, prefix + "TotalSizeBytes", this.TotalSizeBytes);
        this.setParamSimple(map, prefix + "ObjectCount", this.ObjectCount);

    }
}

