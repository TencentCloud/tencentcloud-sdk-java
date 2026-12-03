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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class HotWordsTemplate extends AbstractModel {

    /**
    * <p>模板 ID 。 CreateHotWordsTemplate 时，此参数不传。<br>ModifyHotWordsTemplate 时，此参数必传。</p>
    */
    @SerializedName("TemplateId")
    @Expose
    private Long TemplateId;

    /**
    * <p>模板名称。 CreateHotWordsTemplate 必填。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>热词|权重， 逗号分隔。</p>
    */
    @SerializedName("WordList")
    @Expose
    private String WordList;

    /**
    * <p>创建时间。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新时间。</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>词库类型. hotword:热词; term:术语词库。</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>术语库id,仅当type为term时有效。</p>
    */
    @SerializedName("TermBase")
    @Expose
    private String TermBase;

    /**
    * <p>术语时有效，源语言。</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>术语时有效，目标语言。</p>
    */
    @SerializedName("Target")
    @Expose
    private String Target;

    /**
    * <p>术语时有效，是否双向。</p>
    */
    @SerializedName("Reversible")
    @Expose
    private Boolean Reversible;

    /**
    * <p>术语时有效，术语对。</p>
    */
    @SerializedName("TermPhrase")
    @Expose
    private TermPhrase [] TermPhrase;

    /**
     * Get <p>模板 ID 。 CreateHotWordsTemplate 时，此参数不传。<br>ModifyHotWordsTemplate 时，此参数必传。</p> 
     * @return TemplateId <p>模板 ID 。 CreateHotWordsTemplate 时，此参数不传。<br>ModifyHotWordsTemplate 时，此参数必传。</p>
     */
    public Long getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set <p>模板 ID 。 CreateHotWordsTemplate 时，此参数不传。<br>ModifyHotWordsTemplate 时，此参数必传。</p>
     * @param TemplateId <p>模板 ID 。 CreateHotWordsTemplate 时，此参数不传。<br>ModifyHotWordsTemplate 时，此参数必传。</p>
     */
    public void setTemplateId(Long TemplateId) {
        this.TemplateId = TemplateId;
    }

    /**
     * Get <p>模板名称。 CreateHotWordsTemplate 必填。</p> 
     * @return Name <p>模板名称。 CreateHotWordsTemplate 必填。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>模板名称。 CreateHotWordsTemplate 必填。</p>
     * @param Name <p>模板名称。 CreateHotWordsTemplate 必填。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>描述</p> 
     * @return Description <p>描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述</p>
     * @param Description <p>描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>热词|权重， 逗号分隔。</p> 
     * @return WordList <p>热词|权重， 逗号分隔。</p>
     */
    public String getWordList() {
        return this.WordList;
    }

    /**
     * Set <p>热词|权重， 逗号分隔。</p>
     * @param WordList <p>热词|权重， 逗号分隔。</p>
     */
    public void setWordList(String WordList) {
        this.WordList = WordList;
    }

    /**
     * Get <p>创建时间。</p> 
     * @return CreateTime <p>创建时间。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间。</p>
     * @param CreateTime <p>创建时间。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间。</p> 
     * @return UpdateTime <p>更新时间。</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间。</p>
     * @param UpdateTime <p>更新时间。</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>词库类型. hotword:热词; term:术语词库。</p> 
     * @return Type <p>词库类型. hotword:热词; term:术语词库。</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>词库类型. hotword:热词; term:术语词库。</p>
     * @param Type <p>词库类型. hotword:热词; term:术语词库。</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>术语库id,仅当type为term时有效。</p> 
     * @return TermBase <p>术语库id,仅当type为term时有效。</p>
     */
    public String getTermBase() {
        return this.TermBase;
    }

    /**
     * Set <p>术语库id,仅当type为term时有效。</p>
     * @param TermBase <p>术语库id,仅当type为term时有效。</p>
     */
    public void setTermBase(String TermBase) {
        this.TermBase = TermBase;
    }

    /**
     * Get <p>术语时有效，源语言。</p> 
     * @return Source <p>术语时有效，源语言。</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>术语时有效，源语言。</p>
     * @param Source <p>术语时有效，源语言。</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>术语时有效，目标语言。</p> 
     * @return Target <p>术语时有效，目标语言。</p>
     */
    public String getTarget() {
        return this.Target;
    }

    /**
     * Set <p>术语时有效，目标语言。</p>
     * @param Target <p>术语时有效，目标语言。</p>
     */
    public void setTarget(String Target) {
        this.Target = Target;
    }

    /**
     * Get <p>术语时有效，是否双向。</p> 
     * @return Reversible <p>术语时有效，是否双向。</p>
     */
    public Boolean getReversible() {
        return this.Reversible;
    }

    /**
     * Set <p>术语时有效，是否双向。</p>
     * @param Reversible <p>术语时有效，是否双向。</p>
     */
    public void setReversible(Boolean Reversible) {
        this.Reversible = Reversible;
    }

    /**
     * Get <p>术语时有效，术语对。</p> 
     * @return TermPhrase <p>术语时有效，术语对。</p>
     */
    public TermPhrase [] getTermPhrase() {
        return this.TermPhrase;
    }

    /**
     * Set <p>术语时有效，术语对。</p>
     * @param TermPhrase <p>术语时有效，术语对。</p>
     */
    public void setTermPhrase(TermPhrase [] TermPhrase) {
        this.TermPhrase = TermPhrase;
    }

    public HotWordsTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public HotWordsTemplate(HotWordsTemplate source) {
        if (source.TemplateId != null) {
            this.TemplateId = new Long(source.TemplateId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.WordList != null) {
            this.WordList = new String(source.WordList);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.TermBase != null) {
            this.TermBase = new String(source.TermBase);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Target != null) {
            this.Target = new String(source.Target);
        }
        if (source.Reversible != null) {
            this.Reversible = new Boolean(source.Reversible);
        }
        if (source.TermPhrase != null) {
            this.TermPhrase = new TermPhrase[source.TermPhrase.length];
            for (int i = 0; i < source.TermPhrase.length; i++) {
                this.TermPhrase[i] = new TermPhrase(source.TermPhrase[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "WordList", this.WordList);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "TermBase", this.TermBase);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Target", this.Target);
        this.setParamSimple(map, prefix + "Reversible", this.Reversible);
        this.setParamArrayObj(map, prefix + "TermPhrase.", this.TermPhrase);

    }
}

