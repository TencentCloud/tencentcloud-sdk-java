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

public class MemoryScopeSummary extends AbstractModel {

    /**
    * 调用者是否可见该级记忆。Agent 级仅创建人与管理员可见，其他人为 false 且不含任何内容
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Visible")
    @Expose
    private Boolean Visible;

    /**
    * 平台已保存的概览，空串表示尚未生成或还没有记忆。只读已保存的，不触发重新生成，可能落后于最新写入
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Summary")
    @Expose
    private String Summary;

    /**
    * 概览的生成时间（RFC3339，UTC）；没有概览时不返回
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GeneratedTime")
    @Expose
    private String GeneratedTime;

    /**
    * 为 true 表示读取概览失败（平台暂时不可用），应提示稍后重试，不能当作“尚无概览”；最近一次修改 / 导入来自本地记录，不受影响
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SummaryUnavailable")
    @Expose
    private Boolean SummaryUnavailable;

    /**
    * 最近一次对话修改；没修改过不返回
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LatestEdit")
    @Expose
    private MemoryEditStatus LatestEdit;

    /**
    * 最近一次导入；没导入过不返回
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LatestImport")
    @Expose
    private MemoryImportStatus LatestImport;

    /**
     * Get 调用者是否可见该级记忆。Agent 级仅创建人与管理员可见，其他人为 false 且不含任何内容
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Visible 调用者是否可见该级记忆。Agent 级仅创建人与管理员可见，其他人为 false 且不含任何内容
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getVisible() {
        return this.Visible;
    }

    /**
     * Set 调用者是否可见该级记忆。Agent 级仅创建人与管理员可见，其他人为 false 且不含任何内容
注意：此字段可能返回 null，表示取不到有效值。
     * @param Visible 调用者是否可见该级记忆。Agent 级仅创建人与管理员可见，其他人为 false 且不含任何内容
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVisible(Boolean Visible) {
        this.Visible = Visible;
    }

    /**
     * Get 平台已保存的概览，空串表示尚未生成或还没有记忆。只读已保存的，不触发重新生成，可能落后于最新写入
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Summary 平台已保存的概览，空串表示尚未生成或还没有记忆。只读已保存的，不触发重新生成，可能落后于最新写入
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSummary() {
        return this.Summary;
    }

    /**
     * Set 平台已保存的概览，空串表示尚未生成或还没有记忆。只读已保存的，不触发重新生成，可能落后于最新写入
注意：此字段可能返回 null，表示取不到有效值。
     * @param Summary 平台已保存的概览，空串表示尚未生成或还没有记忆。只读已保存的，不触发重新生成，可能落后于最新写入
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSummary(String Summary) {
        this.Summary = Summary;
    }

    /**
     * Get 概览的生成时间（RFC3339，UTC）；没有概览时不返回
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GeneratedTime 概览的生成时间（RFC3339，UTC）；没有概览时不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGeneratedTime() {
        return this.GeneratedTime;
    }

    /**
     * Set 概览的生成时间（RFC3339，UTC）；没有概览时不返回
注意：此字段可能返回 null，表示取不到有效值。
     * @param GeneratedTime 概览的生成时间（RFC3339，UTC）；没有概览时不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGeneratedTime(String GeneratedTime) {
        this.GeneratedTime = GeneratedTime;
    }

    /**
     * Get 为 true 表示读取概览失败（平台暂时不可用），应提示稍后重试，不能当作“尚无概览”；最近一次修改 / 导入来自本地记录，不受影响
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SummaryUnavailable 为 true 表示读取概览失败（平台暂时不可用），应提示稍后重试，不能当作“尚无概览”；最近一次修改 / 导入来自本地记录，不受影响
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getSummaryUnavailable() {
        return this.SummaryUnavailable;
    }

    /**
     * Set 为 true 表示读取概览失败（平台暂时不可用），应提示稍后重试，不能当作“尚无概览”；最近一次修改 / 导入来自本地记录，不受影响
注意：此字段可能返回 null，表示取不到有效值。
     * @param SummaryUnavailable 为 true 表示读取概览失败（平台暂时不可用），应提示稍后重试，不能当作“尚无概览”；最近一次修改 / 导入来自本地记录，不受影响
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSummaryUnavailable(Boolean SummaryUnavailable) {
        this.SummaryUnavailable = SummaryUnavailable;
    }

    /**
     * Get 最近一次对话修改；没修改过不返回
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LatestEdit 最近一次对话修改；没修改过不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemoryEditStatus getLatestEdit() {
        return this.LatestEdit;
    }

    /**
     * Set 最近一次对话修改；没修改过不返回
注意：此字段可能返回 null，表示取不到有效值。
     * @param LatestEdit 最近一次对话修改；没修改过不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLatestEdit(MemoryEditStatus LatestEdit) {
        this.LatestEdit = LatestEdit;
    }

    /**
     * Get 最近一次导入；没导入过不返回
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LatestImport 最近一次导入；没导入过不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemoryImportStatus getLatestImport() {
        return this.LatestImport;
    }

    /**
     * Set 最近一次导入；没导入过不返回
注意：此字段可能返回 null，表示取不到有效值。
     * @param LatestImport 最近一次导入；没导入过不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLatestImport(MemoryImportStatus LatestImport) {
        this.LatestImport = LatestImport;
    }

    public MemoryScopeSummary() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryScopeSummary(MemoryScopeSummary source) {
        if (source.Visible != null) {
            this.Visible = new Boolean(source.Visible);
        }
        if (source.Summary != null) {
            this.Summary = new String(source.Summary);
        }
        if (source.GeneratedTime != null) {
            this.GeneratedTime = new String(source.GeneratedTime);
        }
        if (source.SummaryUnavailable != null) {
            this.SummaryUnavailable = new Boolean(source.SummaryUnavailable);
        }
        if (source.LatestEdit != null) {
            this.LatestEdit = new MemoryEditStatus(source.LatestEdit);
        }
        if (source.LatestImport != null) {
            this.LatestImport = new MemoryImportStatus(source.LatestImport);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Visible", this.Visible);
        this.setParamSimple(map, prefix + "Summary", this.Summary);
        this.setParamSimple(map, prefix + "GeneratedTime", this.GeneratedTime);
        this.setParamSimple(map, prefix + "SummaryUnavailable", this.SummaryUnavailable);
        this.setParamObj(map, prefix + "LatestEdit.", this.LatestEdit);
        this.setParamObj(map, prefix + "LatestImport.", this.LatestImport);

    }
}

