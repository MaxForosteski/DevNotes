import { PageTitle } from "@components/pageTitle";
import { Header } from "@components/header";
import { NotesListContainer, NotesListTitleText, NotesListTitleContainer, NotesListActionContainer, NotesListActionNew, NotesListPlusIcon, NotesListActionNewText, NotesListWrapper, NotesListCard, NotesListCardTitle, NotesListCardtitleText, NotesListCardContent, NotesListCardContentText, NotesListCardLanguage, NotesListCardLanguageText} from './style';
import { IoMdAdd } from "react-icons/io";


//Lista de notas de dev
export const NotesList: React.FC<{}> = () => {
    return (
        <>
            <PageTitle title='Notes'/>
            <Header />

            <NotesListContainer>

                <NotesListTitleContainer>

                    <NotesListTitleText>Notas</NotesListTitleText>

                    <NotesListActionContainer>
                        <NotesListActionNew>
                            <NotesListPlusIcon><IoMdAdd/></NotesListPlusIcon>
                            <NotesListActionNewText>Nova Nota</NotesListActionNewText>
                        </NotesListActionNew>
                    </NotesListActionContainer>

                </NotesListTitleContainer>
                
                <NotesListWrapper>

                    <NotesListCard>

                        <NotesListCardTitle>
                            <NotesListCardtitleText>Teste</NotesListCardtitleText>
                        </NotesListCardTitle>

                        <NotesListCardContent>
                            <NotesListCardContentText>teste teste teste teste</NotesListCardContentText>                           
                        </NotesListCardContent>

                        <NotesListCardLanguage>
                            <NotesListCardLanguageText>Java Teste</NotesListCardLanguageText>
                        </NotesListCardLanguage>

                    </NotesListCard>

                </NotesListWrapper>

            </NotesListContainer>
        </>
    );
}

export default NotesList;