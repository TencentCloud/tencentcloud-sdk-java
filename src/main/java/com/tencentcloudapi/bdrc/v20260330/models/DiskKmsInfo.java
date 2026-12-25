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
package com.tencentcloudapi.bdrc.v20260330.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DiskKmsInfo extends AbstractModel {

    /**
    * <p>生产端云盘ID</p>
    */
    @SerializedName("SourceDiskId")
    @Expose
    private String SourceDiskId;

    /**
    * <p>目标端云盘使用的 KMS ID，只有生产端为加密盘时需要传，不传使用默认 KMS。</p>
    */
    @SerializedName("TargetKmsKeyId")
    @Expose
    private String TargetKmsKeyId;

    /**
     * Get <p>生产端云盘ID</p> 
     * @return SourceDiskId <p>生产端云盘ID</p>
     */
    public String getSourceDiskId() {
        return this.SourceDiskId;
    }

    /**
     * Set <p>生产端云盘ID</p>
     * @param SourceDiskId <p>生产端云盘ID</p>
     */
    public void setSourceDiskId(String SourceDiskId) {
        this.SourceDiskId = SourceDiskId;
    }

    /**
     * Get <p>目标端云盘使用的 KMS ID，只有生产端为加密盘时需要传，不传使用默认 KMS。</p> 
     * @return TargetKmsKeyId <p>目标端云盘使用的 KMS ID，只有生产端为加密盘时需要传，不传使用默认 KMS。</p>
     */
    public String getTargetKmsKeyId() {
        return this.TargetKmsKeyId;
    }

    /**
     * Set <p>目标端云盘使用的 KMS ID，只有生产端为加密盘时需要传，不传使用默认 KMS。</p>
     * @param TargetKmsKeyId <p>目标端云盘使用的 KMS ID，只有生产端为加密盘时需要传，不传使用默认 KMS。</p>
     */
    public void setTargetKmsKeyId(String TargetKmsKeyId) {
        this.TargetKmsKeyId = TargetKmsKeyId;
    }

    public DiskKmsInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DiskKmsInfo(DiskKmsInfo source) {
        if (source.SourceDiskId != null) {
            this.SourceDiskId = new String(source.SourceDiskId);
        }
        if (source.TargetKmsKeyId != null) {
            this.TargetKmsKeyId = new String(source.TargetKmsKeyId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceDiskId", this.SourceDiskId);
        this.setParamSimple(map, prefix + "TargetKmsKeyId", this.TargetKmsKeyId);

    }
}

