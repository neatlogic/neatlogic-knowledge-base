package neatlogic.framework.knowledge.dao.mapper;

import neatlogic.framework.knowledge.dto.KnowledgeDocumentTypeVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface KnowledgeDocumentTypeMapper {
    /** 批量检查待保存分类是否占用其他库的标识。 */
    int countForeignTypes(@Param("circleId") Long circleId, @Param("uuids") List<String> uuids);

    /** 现用分类及未完成稿件的目标分类不能移除。 */
    List<String> getReferencedTypeUuids(Long circleId);

    public Integer getMaxRhtCode(Long knowledgeCircleId);

    public int checkTypeIsExists(String uuid);

    public List<KnowledgeDocumentTypeVo> searchType(KnowledgeDocumentTypeVo vo);

    public List<KnowledgeDocumentTypeVo> getTypeByParentUuid(@Param("parentUuid") String parentUuid, @Param("knowledgeCircleId") Long knowledgeCircleId);

    public List<KnowledgeDocumentTypeVo> getTypeForTree(@Param("lft") Integer lft, @Param("rht") Integer rht, @Param("knowledgeCircleId") Long knowledgeCircleId);

    public int getDocumentCountByLftRht(@Param("lft") Integer lft, @Param("rht") Integer rht, @Param("knowledgeCircleId") Long knowledgeCircleId);

    public List<String> getAncestorsAndSelfNameByLftRht(@Param("lft") Integer lft, @Param("rht") Integer rht, @Param("knowledgeCircleId") Long knowledgeCircleId);

    public KnowledgeDocumentTypeVo getTypeByUuid(String uuid);

    public List<KnowledgeDocumentTypeVo> getAncestorsAndSelfByLftRht(@Param("lft") Integer lft, @Param("rht") Integer rht, @Param("circleId") Long circleId);

    public List<KnowledgeDocumentTypeVo> getTypeChildCountListByUuidList(List<String> uuidList);

    public List<KnowledgeDocumentTypeVo> getChildAndSelfByLftRht(@Param("lft") Integer lft, @Param("rht") Integer rht, @Param("circleId") Long circleId);

    public int getDocumentCountByUuid(String uuid);

    public void updateTypeLeftRightCode(@Param("uuid") String uuid, @Param("lft") Integer lft, @Param("rht") Integer rht);

    public void batchInsertType(@Param("list") List<KnowledgeDocumentTypeVo> list);

    public void deleteTypeByCircleId(Long knowledgeCircleId);

}
