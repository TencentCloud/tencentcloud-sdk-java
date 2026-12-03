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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RuleContentMemShellScan extends AbstractModel {

    /**
    * <p>内存马扫描规则匹配字段逻辑符</p><p>枚举值：</p><ul><li>0： 表示and，已填写的正则全部命中</li><li>1： 表示or，已填写的正则任一命中</li></ul>
    */
    @SerializedName("LogicalSymbol")
    @Expose
    private Long LogicalSymbol;

    /**
    * <p>类名匹配正则</p>
    */
    @SerializedName("ClassNameRegexp")
    @Expose
    private String ClassNameRegexp;

    /**
    * <p>父类名匹配正则</p>
    */
    @SerializedName("SuperClassNameRegexp")
    @Expose
    private String SuperClassNameRegexp;

    /**
    * <p>继承的接口匹配正则</p>
    */
    @SerializedName("InterfacesRegexp")
    @Expose
    private String InterfacesRegexp;

    /**
    * <p>注释匹配正则</p>
    */
    @SerializedName("AnnotationsRegexp")
    @Expose
    private String AnnotationsRegexp;

    /**
    * <p>所属类加载器</p>
    */
    @SerializedName("LoaderClassNameRegexp")
    @Expose
    private String LoaderClassNameRegexp;

    /**
     * Get <p>内存马扫描规则匹配字段逻辑符</p><p>枚举值：</p><ul><li>0： 表示and，已填写的正则全部命中</li><li>1： 表示or，已填写的正则任一命中</li></ul> 
     * @return LogicalSymbol <p>内存马扫描规则匹配字段逻辑符</p><p>枚举值：</p><ul><li>0： 表示and，已填写的正则全部命中</li><li>1： 表示or，已填写的正则任一命中</li></ul>
     */
    public Long getLogicalSymbol() {
        return this.LogicalSymbol;
    }

    /**
     * Set <p>内存马扫描规则匹配字段逻辑符</p><p>枚举值：</p><ul><li>0： 表示and，已填写的正则全部命中</li><li>1： 表示or，已填写的正则任一命中</li></ul>
     * @param LogicalSymbol <p>内存马扫描规则匹配字段逻辑符</p><p>枚举值：</p><ul><li>0： 表示and，已填写的正则全部命中</li><li>1： 表示or，已填写的正则任一命中</li></ul>
     */
    public void setLogicalSymbol(Long LogicalSymbol) {
        this.LogicalSymbol = LogicalSymbol;
    }

    /**
     * Get <p>类名匹配正则</p> 
     * @return ClassNameRegexp <p>类名匹配正则</p>
     */
    public String getClassNameRegexp() {
        return this.ClassNameRegexp;
    }

    /**
     * Set <p>类名匹配正则</p>
     * @param ClassNameRegexp <p>类名匹配正则</p>
     */
    public void setClassNameRegexp(String ClassNameRegexp) {
        this.ClassNameRegexp = ClassNameRegexp;
    }

    /**
     * Get <p>父类名匹配正则</p> 
     * @return SuperClassNameRegexp <p>父类名匹配正则</p>
     */
    public String getSuperClassNameRegexp() {
        return this.SuperClassNameRegexp;
    }

    /**
     * Set <p>父类名匹配正则</p>
     * @param SuperClassNameRegexp <p>父类名匹配正则</p>
     */
    public void setSuperClassNameRegexp(String SuperClassNameRegexp) {
        this.SuperClassNameRegexp = SuperClassNameRegexp;
    }

    /**
     * Get <p>继承的接口匹配正则</p> 
     * @return InterfacesRegexp <p>继承的接口匹配正则</p>
     */
    public String getInterfacesRegexp() {
        return this.InterfacesRegexp;
    }

    /**
     * Set <p>继承的接口匹配正则</p>
     * @param InterfacesRegexp <p>继承的接口匹配正则</p>
     */
    public void setInterfacesRegexp(String InterfacesRegexp) {
        this.InterfacesRegexp = InterfacesRegexp;
    }

    /**
     * Get <p>注释匹配正则</p> 
     * @return AnnotationsRegexp <p>注释匹配正则</p>
     */
    public String getAnnotationsRegexp() {
        return this.AnnotationsRegexp;
    }

    /**
     * Set <p>注释匹配正则</p>
     * @param AnnotationsRegexp <p>注释匹配正则</p>
     */
    public void setAnnotationsRegexp(String AnnotationsRegexp) {
        this.AnnotationsRegexp = AnnotationsRegexp;
    }

    /**
     * Get <p>所属类加载器</p> 
     * @return LoaderClassNameRegexp <p>所属类加载器</p>
     */
    public String getLoaderClassNameRegexp() {
        return this.LoaderClassNameRegexp;
    }

    /**
     * Set <p>所属类加载器</p>
     * @param LoaderClassNameRegexp <p>所属类加载器</p>
     */
    public void setLoaderClassNameRegexp(String LoaderClassNameRegexp) {
        this.LoaderClassNameRegexp = LoaderClassNameRegexp;
    }

    public RuleContentMemShellScan() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleContentMemShellScan(RuleContentMemShellScan source) {
        if (source.LogicalSymbol != null) {
            this.LogicalSymbol = new Long(source.LogicalSymbol);
        }
        if (source.ClassNameRegexp != null) {
            this.ClassNameRegexp = new String(source.ClassNameRegexp);
        }
        if (source.SuperClassNameRegexp != null) {
            this.SuperClassNameRegexp = new String(source.SuperClassNameRegexp);
        }
        if (source.InterfacesRegexp != null) {
            this.InterfacesRegexp = new String(source.InterfacesRegexp);
        }
        if (source.AnnotationsRegexp != null) {
            this.AnnotationsRegexp = new String(source.AnnotationsRegexp);
        }
        if (source.LoaderClassNameRegexp != null) {
            this.LoaderClassNameRegexp = new String(source.LoaderClassNameRegexp);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogicalSymbol", this.LogicalSymbol);
        this.setParamSimple(map, prefix + "ClassNameRegexp", this.ClassNameRegexp);
        this.setParamSimple(map, prefix + "SuperClassNameRegexp", this.SuperClassNameRegexp);
        this.setParamSimple(map, prefix + "InterfacesRegexp", this.InterfacesRegexp);
        this.setParamSimple(map, prefix + "AnnotationsRegexp", this.AnnotationsRegexp);
        this.setParamSimple(map, prefix + "LoaderClassNameRegexp", this.LoaderClassNameRegexp);

    }
}

