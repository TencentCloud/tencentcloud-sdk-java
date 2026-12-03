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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteVolumeTemplateRequest extends AbstractModel {

    /**
    * <p>稳定 VolumeTemplate ID，格式 volt-xxxxxxxx</p>
    */
    @SerializedName("VolumeTemplateId")
    @Expose
    private String VolumeTemplateId;

    /**
    * <p>Template 名称 </p><p>和 VolumeTemplateId 二选一</p>
    */
    @SerializedName("VolumeTemplateName")
    @Expose
    private String VolumeTemplateName;

    /**
     * Get <p>稳定 VolumeTemplate ID，格式 volt-xxxxxxxx</p> 
     * @return VolumeTemplateId <p>稳定 VolumeTemplate ID，格式 volt-xxxxxxxx</p>
     */
    public String getVolumeTemplateId() {
        return this.VolumeTemplateId;
    }

    /**
     * Set <p>稳定 VolumeTemplate ID，格式 volt-xxxxxxxx</p>
     * @param VolumeTemplateId <p>稳定 VolumeTemplate ID，格式 volt-xxxxxxxx</p>
     */
    public void setVolumeTemplateId(String VolumeTemplateId) {
        this.VolumeTemplateId = VolumeTemplateId;
    }

    /**
     * Get <p>Template 名称 </p><p>和 VolumeTemplateId 二选一</p> 
     * @return VolumeTemplateName <p>Template 名称 </p><p>和 VolumeTemplateId 二选一</p>
     */
    public String getVolumeTemplateName() {
        return this.VolumeTemplateName;
    }

    /**
     * Set <p>Template 名称 </p><p>和 VolumeTemplateId 二选一</p>
     * @param VolumeTemplateName <p>Template 名称 </p><p>和 VolumeTemplateId 二选一</p>
     */
    public void setVolumeTemplateName(String VolumeTemplateName) {
        this.VolumeTemplateName = VolumeTemplateName;
    }

    public DeleteVolumeTemplateRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteVolumeTemplateRequest(DeleteVolumeTemplateRequest source) {
        if (source.VolumeTemplateId != null) {
            this.VolumeTemplateId = new String(source.VolumeTemplateId);
        }
        if (source.VolumeTemplateName != null) {
            this.VolumeTemplateName = new String(source.VolumeTemplateName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VolumeTemplateId", this.VolumeTemplateId);
        this.setParamSimple(map, prefix + "VolumeTemplateName", this.VolumeTemplateName);

    }
}

